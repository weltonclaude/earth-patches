package app.earth.patches.youtube.branding

import app.revanced.patcher.patch.PatchException
import app.revanced.patcher.patch.ResourcePatchContext
import app.revanced.patcher.patch.resourcePatch
import org.w3c.dom.Element
import org.w3c.dom.NodeList

private const val APP_NAME = "Earth"
private const val LAUNCHER_ICON = "@mipmap/earth_launcher"
private const val NOTIFICATION_ICON = "drawable/earth_notification_icon.xml"

private val iconFiles =
    listOf("mdpi", "hdpi", "xhdpi", "xxhdpi", "xxxhdpi").flatMap {
        listOf("mipmap-$it/earth_launcher_background.png", "mipmap-$it/earth_launcher_foreground.png")
    } + "mipmap-anydpi/earth_launcher.xml" + "drawable/earth_launcher_monochrome.xml"

private object Bundled {
    fun open(path: String) = Bundled::class.java.classLoader!!.getResourceAsStream("earth/$path")
        ?: throw PatchException("Arquivo ausente no pacote: $path")
}

private fun ResourcePatchContext.copyBundled(source: String, target: String = source) {
    val file = this["res/$target", false]
    file.parentFile?.mkdirs()
    Bundled.open(source).use { input -> file.outputStream().use { input.copyTo(it) } }
}

private fun NodeList.elements() = (0 until length).map { item(it) as Element }

private fun Element.isLauncher() = getElementsByTagName("category").elements().any {
    it.getAttribute("android:name") == "android.intent.category.LAUNCHER"
}

/**
 * O nome do patch importa: o ReVanced aplica em ordem alfabetica e roda afterDependents na ordem
 * inversa. "Branding Earth" vem antes de "Custom branding", portanto termina depois dele e prevalece.
 */
@Suppress("unused")
val brandingEarthPatch = resourcePatch(
    name = "Branding Earth",
    description = "Muda o nome do app para Earth e usa o icone do Earth.",
) {
    compatibleWith("com.google.android.youtube")

    apply {
        iconFiles.forEach { copyBundled(it) }
    }

    afterDependents {
        document("AndroidManifest.xml").use { document ->
            val application = document.getElementsByTagName("application").item(0) as Element
            val launchers = listOf("activity", "activity-alias")
                .flatMap { document.getElementsByTagName(it).elements() }
                .filter { it.isLauncher() }

            if (launchers.isEmpty()) throw PatchException("Nenhum atalho de abertura encontrado no app.")

            // Altera todos os atalhos: o ReVanced pode alternar entre eles nas configuracoes.
            (launchers + application).forEach {
                it.setAttribute("android:label", APP_NAME)
                it.setAttribute("android:icon", LAUNCHER_ICON)
                if (it.hasAttribute("android:roundIcon")) it.setAttribute("android:roundIcon", LAUNCHER_ICON)
            }
        }

        // So existe quando o "Custom branding" oficial tambem foi aplicado.
        if (this["res/drawable/revanced_notification_icon.xml", false].exists()) {
            copyBundled(NOTIFICATION_ICON, "drawable/revanced_notification_icon.xml")
        }
    }
}
