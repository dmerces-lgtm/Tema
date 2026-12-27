Leonida GTA VI Launcher — projeto Android Studio

Inclui wallpaper temático e launcher HOME com relógio/data, clima visual, pesquisa,
ícones temáticos e acesso às aplicações instaladas.

Como gerar APK:
1. Extrair o ZIP.
2. Abrir a pasta LeonidaGTA6Launcher no Android Studio.
3. Esperar a sincronização do Gradle e instalar os componentes Android SDK pedidos.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. O APK de debug fica em app/build/outputs/apk/debug/app-debug.apk.
6. Instalar no Xiaomi e escolher “Leonida GTA VI Launcher” como aplicação Ecrã inicial.

Nota: este projeto é uma primeira versão funcional e pode precisar de pequenos ajustes
conforme a versão do Android Studio/SDK instalada. Os ícones são gráficos temáticos
dentro do launcher; não substituem automaticamente os ícones de apps noutros ecrãs.


COMPILAÇÃO AUTOMÁTICA SEM PC (GitHub Actions)
1. No telemóvel, entra em https://github.com e cria sessão/conta.
2. Cria um repositório novo (por exemplo: LeonidaGTA6Launcher).
3. Extrai este ZIP no telemóvel e envia o CONTEÚDO da pasta LeonidaGTA6Launcher
   para a raiz do repositório (incluindo a pasta oculta .github).
4. No repositório, abre o separador Actions e ativa os workflows, se solicitado.
5. Escolhe "Build Leonida GTA VI Launcher APK" e carrega em "Run workflow".
6. Quando terminar com sucesso, abre a execução e descarrega o artefacto
   "Leonida-GTA6-Launcher-APK". Extrai o ZIP do artefacto para obter app-debug.apk.
7. Abre o APK no Xiaomi e autoriza a instalação desta origem, se o Android pedir.

O workflow usa Java 17 e Gradle 8.9 e compila um APK de debug instalável.
Não é necessário publicar o APK nem tornar o repositório público.
