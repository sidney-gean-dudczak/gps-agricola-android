# GPS Agrícola

Fundação de um aplicativo Android nativo para apoio à pulverização agrícola. O projeto foi iniciado com foco em funcionamento offline, separação de responsabilidades e evolução incremental para recursos de geoprocessamento e navegação em lavouras.

> **Status:** Fase 2.1 concluída — leitura de localização GPS real.

## Objetivo

O GPS Agrícola pretende auxiliar operadores de tratores e pulverizadores de barras no planejamento e acompanhamento de operações agrícolas, usando localização GNSS do dispositivo e dados armazenados localmente.

As funcionalidades de campo serão implementadas em fases posteriores. Esta versão não realiza medições agrícolas nem deve ser usada como instrumento de orientação operacional.

## Funcionalidades implementadas

Nesta versão estão disponíveis:

- Tela inicial com o título **GPS AGRÍCOLA**.
- Ações de entrada para mapear lavoura, planejar pulverização, iniciar pulverização e consultar histórico.
- Navegação básica entre a tela inicial e telas informativas.
- Indicador de disponibilidade do GPS baseado em permissão concedida e provedor habilitado no `LocationManager`.
- Solicitação das permissões de localização fina e aproximada.
- Indicador visual de funcionamento offline.
- Tema visual com Material Design 3.
- Leitura de localização GPS real na tela “Mapear lavoura”, com latitude, longitude, precisão estimada, horário da última atualização e estado do GPS.
- Atualização da posição enquanto a tela de mapeamento está ativa, com encerramento do `LocationListener` ao sair dela.
- Tratamento de permissão ausente, GPS desativado e ausência de sinal/posição válida.

As telas de planejamento, pulverização e histórico continuam sendo placeholders e informam que os recursos ainda não foram implementados. A tela de mapeamento exibe a localização GPS real, mas ainda não registra perímetros.

## Funcionalidades ainda não implementadas

Esta versão **não**:

- registra perímetros de lavouras;
- calcula área em hectares;
- marca pontos para definir direção de linhas;
- gera linhas paralelas de pulverização;
- acompanha a posição durante a pulverização;
- registra passadas ou identifica áreas pendentes;
- armazena operações em banco Room;
- exibe mapas online ou offline.

## Tecnologias

- Kotlin `2.0.21`;
- Android nativo;
- Jetpack Compose;
- Material Design 3;
- Android Gradle Plugin `8.7.3`;
- Gradle Wrapper configurado para Gradle `8.9`;
- JDK `17`;
- Android SDK com `compileSdk 35` e `minSdk 26`;
- MVVM com `AndroidViewModel`;
- `LocationManager` para consultar a disponibilidade dos provedores de localização;
- Kotlin Coroutines/Flow e Room ainda não foram adicionados ao código desta fase;
- MapLibre será avaliado em uma fase futura para mapas armazenados offline.

## Arquitetura do projeto

```text
app/src/main/java/br/com/gpsagricola/
├── MainActivity.kt
├── core/
│   ├── navigation/       # NavHost e destinos da aplicação
│   └── ui/theme/         # Tema Material 3
├── data/                 # Ponto de extensão para persistência futura
├── domain/               # Ponto de extensão para regras de negócio
└── feature/
    └── home/             # Tela inicial e estado de disponibilidade do GPS
```

O destino `field` contém a tela de leitura da localização GPS real. Os destinos `planning`, `navigation` e `coverage` continuam informativos. Modelos, casos de uso, entidades Room e repositórios serão adicionados quando cada fluxo for implementado.

## Requisitos de desenvolvimento

- Windows, Linux ou macOS;
- JDK 17;
- Android SDK com API 35;
- Android SDK Build-Tools compatível;
- Gradle Wrapper do projeto;
- Android Studio ou VS Code com extensões para Kotlin/Android;
- Emulador ou dispositivo Android com API 26 ou superior.

O acesso ao GPS no dispositivo exige que o usuário conceda a permissão de localização e que pelo menos um provedor esteja habilitado.

## Compilar e instalar

Na raiz do projeto, execute no Windows:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug
```

Em Linux ou macOS:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

O APK de debug será gerado em `app/build/outputs/apk/debug/app-debug.apk`.

### Situação da validação de compilação

A compilação da versão atual foi concluída com sucesso usando:

```powershell
.\gradle-8.9\bin\gradle.bat assembleDebug
```

Resultado real:

```text
BUILD SUCCESSFUL in 38s
35 actionable tasks: 8 executed, 27 up-to-date
```

O APK foi gerado e instalado em um Redmi Note 12S, onde o aplicativo abriu corretamente. Essa validação confirma a compilação e a inicialização da versão atual, sem indicar que os recursos agrícolas ainda planejados estejam implementados ou funcionais.

### Validação da Fase 2.1

A leitura de localização GPS real foi testada em um Redmi Note 12S. Durante o teste, o aplicativo exibiu estado **Ativo**, latitude e longitude reais, precisão estimada de **2,8 m** e o horário da última atualização.

A precisão depende das condições de recepção do celular, incluindo obstáculos, ambiente, qualidade do receptor, disponibilidade dos satélites e possíveis interferências. O valor exibido não representa precisão garantida para operação agrícola de alta exatidão.

## Roadmap

### Fase 2.2 — Persistência e mapeamento

- Definir entidades de lavoura e operação;
- Adicionar Room e repositórios locais;
- Registrar pontos reais do percurso com `LocationManager`;
- Exibir e persistir o perímetro registrado;
- Calcular a área geográfica em hectares;
- Adicionar validações de precisão e qualidade do sinal.

### Fase 3 — Planejamento de linhas

- Permitir a definição de dois pontos de direção;
- Gerar linhas paralelas dentro do perímetro;
- Configurar a largura da barra;
- Persistir e revisar o planejamento offline.

### Fase 4 — Navegação e cobertura

- Acompanhar a posição atual durante a operação;
- Registrar passadas com dados reais;
- Identificar áreas cobertas e pendentes;
- Avaliar MapLibre e mapas offline.

### Fase 5 — Qualidade operacional

- Testes instrumentados em dispositivos reais;
- Tratamento de perda de sinal e baixa precisão;
- Exportação e importação de dados locais;
- Revisão de usabilidade em campo.

## Limitações do GPS convencional

O GPS/GNSS integrado em celulares possui precisão variável e pode sofrer interferência de obstáculos, relevo, vegetação, clima, multipercurso e qualidade do receptor. A precisão convencional geralmente não é suficiente para garantir orientação centimétrica de pulverização sem técnicas e equipamentos especializados, como RTK, correções diferenciais ou receptores agrícolas dedicados.

O aplicativo não deve ser utilizado como única fonte de segurança operacional. O operador deve avaliar a qualidade do sinal, a precisão informada pelo dispositivo e as condições reais da lavoura antes de tomar decisões de campo.

## Licença

Ainda não foi definida uma licença de distribuição para o projeto.
