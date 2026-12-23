# Earth Patches

Patch para o ReVanced Manager que muda o nome do app para **Earth** e troca o ícone.
Este repositório contém só o patch e as imagens. Não inclui nem distribui nenhum APK.

Projeto independente, sem ligação com Google, YouTube ou ReVanced. Usa o [ReVanced Patcher](https://github.com/ReVanced/revanced-patcher).

## Como usar

1. Instale o [ReVanced Manager](https://revanced.app) e o [MicroG](https://github.com/ReVanced/GmsCore/releases/latest).
2. No Manager, abra **Patches**, toque no lápis, depois no **+**, e escolha **Enter URL**.
3. Cole o link abaixo e ative a atualização automática:

   `https://github.com/weltonclaude/earth-patches/releases/latest/download/patches.json`

4. Em **Apps**, escolha o YouTube. Mantenha os patches recomendados do ReVanced e confira se **Branding Earth** está marcado.
5. Toque em **Patch** e depois em **Install**.

Com o Branding Earth ativo, as opções de nome e ícone nas configurações do ReVanced deixam de ter efeito.

Para atualizar: abra o Manager, entre no YouTube e toque em **Repatch**.

## Como publicar

1. Crie um repositório **público** no GitHub e envie estes arquivos para a branch `main`.
2. A aba **Actions** compila e publica a versão sozinha.
3. Para lançar outra versão, aumente `version` em `gradle.properties` e envie de novo.

## Licença

GPLv3. Veja [LICENSE](LICENSE).
