group = "app.earth"

patches {
    about {
        name = "Earth Patches"
        description = "Nome e icone Earth"
        source = "https://github.com/${System.getenv("GITHUB_REPOSITORY") ?: "local/earth-patches"}"
        author = "Earth"
        contact = "https://github.com/${System.getenv("GITHUB_REPOSITORY") ?: "local/earth-patches"}/issues"
        website = "https://github.com/${System.getenv("GITHUB_REPOSITORY") ?: "local/earth-patches"}"
        license = "GNU General Public License v3.0"
    }
}

dependencies {
    // Exigido pela smali, como no projeto oficial.
    implementation(libs.guava)
}

kotlin {
    compilerOptions {
        // O ReVanced Patcher usa recursos experimentais do Kotlin e e marcado como pre-release.
        freeCompilerArgs.add("-Xskip-prerelease-check")
    }
}
