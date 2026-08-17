# Calculadora Android

Aplicativo de calculadora simples para Android (Java/Kotlin), com interface em modo escuro, teclado numérico e operações básicas (+, −, ×, ÷), além de limpar (C), trocar sinal (±) e percentual (%).

## APK pronto para instalar

O APK de depuração já está compilado e disponível em:

- [`apk/calculadora-debug.apk`](apk/calculadora-debug.apk)

### Como instalar no celular

1. Transfira o arquivo `apk/calculadora-debug.apk` para o seu Android.
2. Em **Configurações → Segurança** (ou **Apps → Acesso especial → Instalar apps desconhecidos**), permita a instalação de apps da origem usada (ex.: navegador ou gerenciador de arquivos).
3. Toque no arquivo `.apk` e confirme a instalação.
4. Abra **Calculadora**.

> É um APK de *debug* (assinado com a chave de depuração do SDK), pronto para instalação em dispositivos de teste. Para publicação na Play Store, gere um build *release* assinado com sua própria chave.

## Especificações

| Item | Valor |
| --- | --- |
| applicationId | `com.amandiogon.calculadora` |
| versionName | 1.0 |
| compileSdk / targetSdk | 34 (Android 14) |
| minSdk | 21 (Android 5.0 Lollipop) |
| Linguagem | Kotlin |
| Build | Gradle 8.2 + AGP 8.2.2 |

## Funcionalidades

- Display com expressão (parte superior) e resultado (parte inferior).
- Dígitos 0–9 e ponto decimal.
- Operações: adição, subtração, multiplicação e divisão.
- `=` para avaliar (encadeamento de operações suportado).
- `C` para limpar tudo.
- `±` para inverter o sinal.
- `%` para percentual (relativo ao valor acumulado em uma operação, ou absoluto se isolado).
- Tratamento de divisão por zero (exibe "Erro").

## Estrutura do projeto

```
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/amandiogon/calculadora/MainActivity.kt
│       └── res/
│           ├── layout/activity_main.xml
│           ├── drawable/ic_launcher_*.xml
│           ├── mipmap-anydpi-v26/ic_launcher*.xml
│           ├── values/{colors,strings,styles,themes}.xml
│           └── xml/backup_rules.xml
├── apk/calculadora-debug.apk
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── gradle/wrapper/
```

## Como compilar do zero

Requisitos: JDK 17 e Android SDK (platform-tools, build-tools;34.0.0, platforms;android-34).

```bash
# 1. Aponte o SDK (crie local.properties apontando para o seu Android SDK)
echo "sdk.dir=$HOME/Android/Sdk" > local.properties

# 2. Build do APK debug
./gradlew :app:assembleDebug

# 3. O APK sai em:
#    app/build/outputs/apk/debug/app-debug.apk
```
