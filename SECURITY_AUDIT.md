# SECURITY_AUDIT.md

**Data da Auditoria:** 06/12/2026  
**Projeto:** NIKA AROMAS — Smart Cleaner  
**Plataforma Alvo:** Android 13 (API 33) — Tablet E1035  

---

## Relatório de Auditoria de Segurança e Privacidade

1. **Permissões Android (`AndroidManifest.xml`)**:
   - `SYSTEM_ALERT_WINDOW`: Utilizada estritamente para exibir a vela flutuante com painel de status interativo. Exige consentimento explícito nas configurações do Android (`Settings.ACTION_MANAGE_OVERLAY_PERMISSION`), conforme as restrições do Android 13.
   - `POST_NOTIFICATIONS`: Declarada para conformidade com a API 33.
   - `FOREGROUND_SERVICE`: Declarada para gerenciar o serviço em primeiro plano da vela flutuante de forma estável.
   - *Nenhuma permissão abusiva (como câmera, microfone, contatos, localização, armazenamento externo amplo) foi solicitada.*

2. **Proteção de Arquivos Pessoais**:
   - O `CacheCleaner` possui uma lista estrita de diretórios proibidos (`DCIM`, `Pictures`, `Movies`, `Music`, `Documents`, `Download`, `Android/data`, `Android/obb`).
   - A limpeza limita-se rigorosamente ao cache interno e externo do próprio aplicativo (`context.cacheDir` e `context.externalCacheDir`).
   - *Garantia:* Fotos, vídeos, documentos, downloads e dados de outros aplicativos do usuário jamais são tocados ou apagados.

3. **Veracidade das Ações de Otimização**:
   - O `MemoryMonitor` utiliza as APIs oficiais do Android (`ActivityManager.MemoryInfo` e `ComponentCallbacks2`).
   - O aplicativo é transparente: informa que o Android gerencia os processos globalmente e executa compactação de memória própria e limpeza de cache interno, sem fazer promessas falsas de encerramento arbitrário de processos de terceiros.

4. **Privacidade e Conectividade**:
   - O aplicativo opera 100% offline.
   - Não contém SDKs de anúncios, telemetria, rastreamento ou analytics.
   - Não coleta nem transmite nenhum dado pessoal para servidores externos.

---
