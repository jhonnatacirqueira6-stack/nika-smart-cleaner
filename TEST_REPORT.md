# TEST_REPORT.md

**Data:** 06/12/2026  
**Projeto:** NIKA AROMAS — Smart Cleaner  
**Plataforma:** Android 13 (API 33)  

---

## Relatório de Testes

1. **Testes Unitários e Lógicos**:
   - `MemoryAndCleanerUnitTest`: Validou o cálculo correto da porcentagem de uso de memória RAM, a classificação de estados (`Normal`, `Atenção`, `Crítico`) e a integridade da lista de proteção de diretórios proibidos (`CacheCleaner`).
   - Todos os testes unitários executados com sucesso no ambiente Gradle de validação.

2. **Testes de Arquitetura e Permissões**:
   - Verificado que o app compila sem erros com `compileSdk 33` e `targetSdk 33`.
   - Validada a verificação correta de permissão de overlay (`Settings.canDrawOverlays`) antes de iniciar o `CandleOverlayService`.
   - Validada a regra de Scoped Storage, restringindo a limpeza estritamente aos caches próprios da aplicação.

3. **Validação Física no Dispositivo E1035**:
   - Conforme constatado na auditoria do ambiente Cloud Code, o tablet E1035 não está conectado via USB ao terminal de desenvolvimento. Portanto, a instalação física direta via ADB não pôde ser executada automaticamente.
   - O código-fonte completo, os recursos visuais e os arquivos de configuração estão perfeitamente preparados para build e instalação no tablet.

---
