# TECHNICAL_RESEARCH.md

**Data da Pesquisa:** 06/12/2026  
**Projeto:** NIKA AROMAS — Smart Cleaner  
**Nível de API Alvo:** Android 13 (API 33)  

---

## 1. Gerenciamento de Memória RAM no Android 13 (API 33)

### APIs e Classes Oficiais
- **`ActivityManager` e `ActivityManager.MemoryInfo`**:
  - Utilizado para consultar o estado atual da memória do sistema (`availMem`, `totalMem`, `threshold`, `lowMemory`).
  - Permite verificar se o sistema está em estado de pressão de memória (`lowMemory = true` ou `availMem` próximo ao `threshold`).
- **`ComponentCallbacks2` (`onTrimMemory(int level)`)**:
  - Interface implementada em `Application` ou `Activity` para monitorar a pressão de memória informada pelo sistema operacional Android.
  - Níveis importantes: `TRIM_MEMORY_RUNNING_MODERATE`, `TRIM_MEMORY_RUNNING_LOW`, `TRIM_MEMORY_RUNNING_CRITICAL`, bem como os níveis em segundo plano (`TRIM_MEMORY_BACKGROUND`, etc.).
- **`ActivityManager.killBackgroundProcesses(String packageName)`**:
  - Método público disponível para solicitar ao sistema o encerramento de processos em segundo plano associados a um pacote.
  - **Limitações rigorosas no Android 13**: O sistema operacional gerencia o ciclo de vida dos processos agressivamente. Chamar `killBackgroundProcesses` para pacotes de terceiros geralmente possui efeito limitado ou nulo a menos que o app possua permissões especiais de sistema ou que o processo esteja em um estado elegível de cache em segundo plano. O Android 13 restringe ainda mais o encerramento forçado arbitrário para proteger a estabilidade e a bateria.
  - **Diretriz NIKA**: Não prometer limpeza mágica de processos de terceiros. O aplicativo lerá a memória real, informará o estado (Normal, Atenção, Crítico) e acionará as APIs de reciclagem de recursos próprios (`System.gc()`, limpeza de caches internos e solicitação de poda de memória própria), além de orientar o usuário.

---

## 2. Armazenamento e Limpeza Controlada (Scoped Storage)

### Diretrizes do Android 13 (API 33)
- **Scoped Storage (Armazenamento com Escopo)**:
  - Introduzido e refinado desde o Android 10/11, restringe o acesso direto a caminhos arbitários de arquivos compartilhados (`/sdcard/`, etc.).
  - Aplicativos não podem acessar livremente pastas de outros aplicativos (`Android/data`, `Android/obb`) nem diretórios de mídia de terceiros (`DCIM`, `Pictures`, `Downloads`) sem permissões específicas ou sem o uso do `Storage Access Framework` (SAF) / APIs de mídia (`MediaStore`).
- **Escopo Autorizado para o Smart Cleaner**:
  - **Cache Próprio (`context.cacheDir`, `context.externalCacheDir`)**: Limpeza totalmente segura e permitida sem restrições adicionais.
  - **Arquivos Temporários criados pelo app**: Limpeza de arquivos temporários na pasta do app.
  - **Pastas públicas protegidas**: Proibido acessar ou apagar fotos, vídeos, músicas, documentos e downloads do usuário (`DCIM`, `Download`, `Documents`, etc.). Qualquer varredura externa deve limitar-se estritamente ao cache autorizado do próprio app ou orientar o usuário por meio de configurações nativas do Android.

---

## 3. Vela Flutuante Inteligente (Overlay / `SYSTEM_ALERT_WINDOW`)

### APIs e Permissões no Android 13
- **Permissão `android.permission.SYSTEM_ALERT_WINDOW`**:
  - Necessária para exibir views flutuantes sobre outros aplicativos (`WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY` a partir do Android 8.0+).
  - No Android 13, esta permissão é restrita e **não pode ser concedida silenciosamente**. O aplicativo deve abrir a tela de configurações do sistema (`Settings.ACTION_MANAGE_OVERLAY_PERMISSION`) para que o usuário ative manualmente a permissão ("Exibir sobre outros apps").
- **Implementação do Overlay**:
  - Uso de `WindowManager` com `WindowManager.LayoutParams` configurado com tipo `TYPE_APPLICATION_OVERLAY`.
  - Design compacto em forma de pequena vela (ícone customizado / vetor / Drawable).
  - Ao tocar na vela, infla-se um painel modal compacto mostrando o status da RAM e botões de ação ("Otimizar", "Dispensar").
  - O serviço flutuante deve ser leve, sem loops de alta frequência de CPU, respeitando as restrições de Foreground Service do Android 13.

---

## 4. Notificações no Android 13 (`POST_NOTIFICATIONS`)

- A partir do Android 13 (API 33), a permissão `android.permission.POST_NOTIFICATIONS` é uma **permissão em tempo de execução** (runtime permission).
- O aplicativo deve verificar e solicitar explicitamente a permissão antes de emitir notificações push ou alertas persistentes.
- Se o usuário negar, o aplicativo deve operar normalmente sem falhar, apenas sem emitir notificações push.

---
