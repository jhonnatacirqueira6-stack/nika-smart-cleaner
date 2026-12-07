# IMPLEMENTATION_PLAN.md

**Data:** 06/12/2026  
**Projeto:** NIKA AROMAS — Smart Cleaner (Android 13)  

---

## 1. Arquitetura do Projeto Android (Kotlin / Native Android)

O projeto será estruturado como um aplicativo Android nativo em **Kotlin**, utilizando Gradle, compatível com Android 13 (API 33) e otimizado para o tablet E1035.

### Estrutura de Pacotes Proposta (`com/nika/aromas/smartcleaner`)
- **`data/`**: Modelos de dados para memória, histórico de limpeza e preferências.
- **`memory/`**: `MemoryMonitor` — Leitura de `MemoryInfo`, cálculo de porcentagem, estado (`Normal`, `Atenção`, `Crítico`), e `ComponentCallbacks2`.
- **`cleaner/`**: `CacheCleaner` — Varredura e limpeza controlada do cache do próprio aplicativo e temporários seguros autorizados.
- **`overlay/`**: `CandleOverlayService` — Serviço de primeiro plano leve para exibição da vela flutuante e painel modal de ações.
- **`ui/`**: 
  - `MainActivity` — Painel principal com indicador de RAM, status, botão de otimização e limpeza.
  - `SettingsActivity` ou diálogo de permissões (Overlay e Notificações).
- **`audit/`**: Logs de segurança e relatórios de auditoria.

---

## 2. Etapas de Desenvolvimento

1. **Estrutura Base do App (Gradle + AndroidManifest.xml)**:
   - Configuração do `minSdk = 24`, `targetSdk = 33`, `compileSdk = 33`.
   - Declaração de permissões necessárias (`SYSTEM_ALERT_WINDOW`, `POST_NOTIFICATIONS`, `FOREGROUND_SERVICE`).
2. **Módulo de Memória (`MemoryMonitor`)**:
   - Leitura de RAM total e livre via `ActivityManager`.
   - Classificação em estados (`Normal` < 70%, `Atenção` 70%-85%, `Crítico` > 85%).
   - Liberação de recursos próprios (`System.gc()`, limpeza de cache interno).
3. **Módulo de Limpeza (`CacheCleaner`)**:
   - Varredura de diretórios de cache locais (`context.cacheDir`, `context.externalCacheDir`).
   - Cálculo de tamanho liberável, prévia detalhada e execução controlada com confirmação.
4. **Módulo da Vela Flutuante (`CandleOverlayService`)**:
   - Criação do serviço de overlay flutuante com ícone de vela estilizado.
   - Painel modal interativo com status da RAM e botão de otimização rápida.
   - Verificação e pedido de permissão `SYSTEM_ALERT_WINDOW`.
5. **Interface Gráfica NIKA AROMAS (`MainActivity`)**:
   - Layout limpo, elegante, com cores claras, tipografia profissional e hierarquia visual clara.
   - Cartões de status da RAM, botão de otimização e ferramenta de limpeza de cache.
6. **Relatórios e Documentação Final**:
   - Geração dos relatórios de testes (`TEST_REPORT.md`), auditoria de segurança (`SECURITY_AUDIT.md`) e guia do usuário (`USER_GUIDE.md`).

---
