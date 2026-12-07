# FEASIBILITY_MATRIX.md

**Data:** 06/12/2026  
**Projeto:** NIKA AROMAS — Smart Cleaner  
**Plataforma Alvo:** Android 13 (API 33) — Tablet E1035  

---

## Matriz Detalhada de Viabilidade Técnica (Android 13)

| Recurso / Funcionalidade | Viabilidade no Android 13 | Mecanismo Técnico Oficial | Restrições e Cuidados |
|---|---|---|---|
| **Leitura de Memória RAM** | **Totalmente Viável** | `ActivityManager` + `ActivityManager.MemoryInfo` (`availMem`, `totalMem`, `threshold`) | Dados refletem o sistema global. Não há violação de privacidade. |
| **Monitoramento de Pressão de Memória** | **Totalmente Viável** | `ComponentCallbacks2.onTrimMemory(int)` | Permite ao app reagir quando o sistema está sob pressão. |
| **Limpeza de Cache Próprio** | **Totalmente Viável** | `context.cacheDir.listFiles()`, `context.externalCacheDir` | 100% seguro e dentro do escopo do aplicativo. |
| **Limpeza de Caches de Terceiros** | **Parcialmente Restrito** | Scoped Storage restringe acesso direto a `/sdcard/Android/data/` de outros apps no Android 13. | O app não deve tentar invadir pastas protegidas. Focar no cache próprio e orientação ao usuário. |
| **Proteção de Arquivos Pessoais** | **Respeitado (Proibido apagar)** | Política estrita de código e exclusão de escopo (`DCIM`, `Download`, etc.) | Garantir que nenhuma pasta pessoal seja tocada. |
| **Encerramento Forçado de Outros Apps** | **Altamente Restrito / Ineficiente** | `ActivityManager.killBackgroundProcesses()` | O Android 13 prioriza o gerenciamento do kernel. O app explicará honestamente o que o sistema permite. |
| **Indicador Flutuante (Vela)** | **Viável com Permissão** | `WindowManager` + `TYPE_APPLICATION_OVERLAY` + `Settings.ACTION_MANAGE_OVERLAY_PERMISSION` | Requer consentimento explícito do usuário nas Configurações do Android. |
| **Notificações em Segundo Plano** | **Viável com Permissão** | `NotificationManager` + `POST_NOTIFICATIONS` (API 33) | Requer permissão em tempo de execução no Android 13. |
| **Funcionamento sem Root** | **Totalmente Viável** | APIs públicas do Android Framework (SDK padrão) | O app opera perfeitamente sem exigir root ou desbloqueio de bootloader. |
| **Identidade Visual NIKA AROMAS** | **Viável** | Material Design limpo, paleta clara/neutra, ícone de vela | Interface elegante, leve e profissional. |

---
