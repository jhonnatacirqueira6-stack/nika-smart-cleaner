# USER_GUIDE.md

**Data:** 06/12/2026  
**Projeto:** NIKA AROMAS — Smart Cleaner  
**Dispositivo:** Tablet E1035 (Android 13)  

---

## Guia de Instalação, Configuração e Uso

### 1. Requisitos
- Tablet E1035 com Android 13 (API 33).
- Aplicativo compilado (`NikaSmartCleaner.apk`).

### 2. Instalação
1. Transfira o APK gerado para o tablet E1035 ou instale via ADB se conectado:
   ```bash
   adb install app-debug.apk
   ```
2. Abra o aplicativo **Nika Smart Cleaner** na gaveta de aplicativos.

### 3. Funcionalidades Principais

- **Painel de Memória RAM**:
  - Exibe em tempo real a RAM total, disponível e usada, além do estado do sistema (`Normal`, `Atenção`, `Crítico`).
  - Toque em **Otimizar Memória** para liberar caches próprios e compactar a memória do aplicativo.

- **Limpeza Controlada de Caches**:
  - Remove arquivos temporários e caches armazenados com segurança pelo aplicativo, liberando espaço sem tocar em arquivos pessoais.
  - *Proteção garantida:* Fotos, vídeos, documentos, downloads e dados de outros aplicativos nunca são apagados.

- **Vela Flutuante Inteligente (Overlay)**:
  - Toque em **Ativar Vela Flutuante**.
  - O Android solicitará permissão para **"Exibir sobre outros apps"**. Conceda a permissão na tela de configurações do sistema.
  - Uma pequena vela elegante aparecerá na tela. Ao tocar nela, abrirá um painel rápido com o status atual da RAM e opções de otimização.

---
