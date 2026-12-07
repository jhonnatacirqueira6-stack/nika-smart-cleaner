# NIKA AROMAS — Smart Cleaner
## Documento de continuidade, arquitetura, instruções e critérios de execução para o Cloud Code

**Projeto:** aplicativo Android de manutenção para tablet E1035  
**Sistema-alvo informado:** Android 13  
**Marca:** NIKA AROMAS  
**Ambiente obrigatório de desenvolvimento:** Cloud Code  
**Idioma da interface:** português do Brasil  
**Princípio central:** segurança, transparência, execução verificável e proteção integral dos dados pessoais.

---

## 1. Objetivo do projeto

Desenvolver um aplicativo Android chamado provisoriamente **NIKA AROMAS — Smart Cleaner**, destinado ao tablet E1035 com Android 13.

O aplicativo terá dois módulos principais:

1. **Otimização inteligente da memória:** analisar a situação da RAM, identificar aplicativos e serviços que possam ser tratados com segurança e executar somente ações permitidas pelo Android e pelo nível real de privilégio do dispositivo.
2. **Limpeza controlada de arquivos:** localizar e remover somente arquivos temporários/cache que sejam comprovadamente seguros e estejam dentro do escopo autorizado. Nunca apagar conteúdo pessoal ou dados de aplicativos.

Além disso, terá um **indicador flutuante em formato de pequena vela**, com identidade visual fornecida pelo usuário, que poderá aparecer sobre outros aplicativos quando houver uma condição relevante de memória. Não deve ser apenas uma notificação comum.

O Cloud Code deve conduzir o trabalho de ponta a ponta, com autonomia para investigar, planejar, implementar, testar, auditar e corrigir. Deve fazer perguntas ao usuário somente quando uma decisão depender de informação, arquivo, autorização física ou credencial que não esteja disponível e não possa ser obtida com segurança por inspeção. Não interromper o trabalho para pedir aprovação de decisões técnicas reversíveis e de baixo risco.

## 2. Regra sobre o ambiente

Todo o trabalho deste projeto será realizado no **Cloud Code**, conforme o ambiente indicado pelo usuário.

- Não migrar o projeto para outro ambiente.
- Não confundir Cloud Code com OmniRoute, OpenCode, Android Studio remoto, serviços em nuvem ou outros projetos.
- Ferramentas auxiliares locais podem ser usadas somente se já estiverem disponíveis no ambiente e forem necessárias para compilar, testar ou inspecionar o aplicativo.
- Antes de executar comandos, identificar o terminal, diretório, ferramentas e SDKs efetivamente disponíveis no Cloud Code.
- Não presumir que Android SDK, Java, Gradle, ADB ou emulador estejam instalados. Verificar.

## 3. Autonomia e política de perguntas

O agente deve trabalhar em fluxo contínuo e autônomo.

### O agente DEVE
- Inspecionar primeiro o ambiente e os arquivos existentes.
- Descobrir a estrutura atual antes de criar ou sobrescrever qualquer arquivo.
- Pesquisar documentação oficial atual do Android para APIs e restrições do Android 13.
- Tomar decisões técnicas conservadoras quando houver mais de uma opção.
- Criar um plano de execução e mantê-lo atualizado neste documento ou em um arquivo `PROJECT_STATUS.md`.
- Implementar em etapas pequenas, testáveis e reversíveis.
- Executar testes, auditorias e verificações após cada etapa relevante.
- Corrigir defeitos encontrados e repetir os testes.
- Registrar claramente o que foi implementado, o que foi testado e o que não foi possível testar.
- Continuar sem pedir autorização para ações locais comuns, não destrutivas e necessárias ao desenvolvimento.

### O agente NÃO DEVE
- Fazer perguntas repetidas sobre decisões que já estejam definidas neste documento.
- Pedir confirmação para cada arquivo, classe, função, teste ou ajuste visual.
- Declarar sucesso sem evidência de execução ou teste.
- inventar capacidades de Android ou afirmar que encerrou processos sem comprovação.
- Usar root, desbloqueio de bootloader, ADB privilegiado, Shizuku, Device Owner ou permissões especiais sem verificar disponibilidade e sem explicar riscos.
- Instalar ferramentas, baixar dependências ou executar ações que possam gerar cobranças sem necessidade. Priorizar ferramentas gratuitas e dependências open source.
- Apagar, modificar ou sobrescrever arquivos pessoais, projetos preexistentes ou configurações do usuário.
- Desativar proteções do Android para simular uma otimização.
- Ocultar falhas ou resultados parciais.

### Quando pode perguntar
Perguntar somente se:
1. for indispensável receber o ícone/imagem original da pequena vela;
2. o Android exigir uma autorização que somente o usuário possa conceder no tablet;
3. for necessária uma decisão que possa apagar dados, alterar configurações sensíveis ou afetar o funcionamento do dispositivo;
4. houver mais de uma interpretação de um requisito que mude materialmente o comportamento ou a segurança do aplicativo;
5. não houver como identificar o dispositivo ou validar um requisito essencial sem informação do usuário.

Se uma informação não estiver disponível, usar placeholder seguro e continuar o restante. Por exemplo, desenvolver o componente da vela com um ícone provisório e substituir pelo arquivo oficial quando o usuário o enviar.

## 4. Primeiro passo obrigatório: reconhecimento do ambiente

Antes de implementar:

1. Identificar o diretório raiz do projeto no Cloud Code.
2. Listar arquivos e pastas existentes.
3. Verificar se já existe projeto Android e identificar sua tecnologia: Kotlin/Java, Gradle, Compose, XML ou outra.
4. Se houver projeto, preservar sua estrutura e fazer backup/commit antes de mudanças relevantes, quando o repositório permitir.
5. Se não houver projeto, escolher uma estrutura Android nativa adequada, preferencialmente Kotlin, após verificar ferramentas e compatibilidade.
6. Verificar versões disponíveis de Java/JDK, Gradle, Android Gradle Plugin, Android SDK e Build Tools.
7. Verificar se há ADB, dispositivo conectado, emulador ou possibilidade de instalar APK.
8. Registrar os resultados em `ENVIRONMENT_AUDIT.md`.

Não declarar que o tablet foi inspecionado se somente o código-fonte foi analisado. Diferenciar claramente:
- inspeção do ambiente de desenvolvimento;
- inspeção do APK;
- inspeção real do tablet E1035.

## 5. Pesquisa técnica obrigatória

Consultar prioritariamente documentação oficial e atualizada:

- Android Developers — gerenciamento de processos e ciclo de vida;
- Android Developers — `ActivityManager` e `ActivityManager.MemoryInfo`;
- Android Developers — `ComponentCallbacks2` e `onTrimMemory`, observando limitações e mudanças de versão;
- Android Developers — armazenamento com escopo (Scoped Storage);
- Android Developers — `Storage Access Framework`;
- Android Developers — permissões especiais e `Settings.canDrawOverlays`;
- Android Developers — notificações e `POST_NOTIFICATIONS` no Android 13;
- Android Developers — foreground services e restrições de execução em segundo plano;
- Android Developers — WorkManager, quando adequado;
- Android Developers — boas práticas de privacidade e segurança.

Usar documentação oficial correspondente ao nível de API do Android 13 (API 33), conferindo também se alguma API foi alterada ou descontinuada em versões posteriores.

Registrar links, data da consulta e decisões técnicas em `TECHNICAL_RESEARCH.md`.

## 6. Limites reais do Android: requisito crítico

Um aplicativo Android comum não possui autoridade irrestrita para encerrar processos de outros aplicativos ou serviços do sistema.

O agente deve comprovar quais ações são possíveis no dispositivo e na modalidade de instalação escolhida.

### Modo padrão, sem root
- Ler informações de memória disponíveis pelas APIs públicas.
- Mostrar memória total, disponível e percentual aproximado de uso, deixando claro que são métricas do sistema.
- Monitorar a própria aplicação e reduzir seu próprio consumo.
- Solicitar ao Android que o sistema gerencie memória conforme APIs públicas disponíveis.
- Identificar, quando permitido, informações de aplicativos sem tentar obter dados privados.
- Oferecer atalhos para configurações do Android quando a ação depender do usuário.
- Não alegar que `killBackgroundProcesses()` limpa livremente processos de terceiros: validar o comportamento e as restrições da versão Android 13.
- Não usar APIs ocultas, reflection proibida ou comandos privilegiados como se fossem recursos normais.

### Recursos privilegiados
Root, app de sistema, Device Owner, Shizuku ou integração do fabricante são possibilidades condicionais, não pressupostos.

Antes de considerar qualquer uma:
1. verificar se o dispositivo realmente oferece suporte;
2. explicar o ganho e o risco;
3. separar a implementação em módulo opcional;
4. manter o modo padrão seguro e funcional;
5. nunca solicitar root ou desbloqueio do bootloader automaticamente.

### Linguagem da interface
Se a ação não for permitida, informar algo como:
“ O Android não permite que este aplicativo encerre esse processo diretamente. O sistema continuará gerenciando a memória.”

Não mostrar mensagens falsas como “12 processos encerrados” sem confirmação técnica confiável.

## 7. Módulo 1 — Otimização inteligente da RAM

Criar uma tela principal com:
- memória RAM total, quando disponível;
- memória disponível;
- percentual aproximado em uso;
- estado: Normal, Atenção ou Crítico;
- botão principal “Otimizar memória”;
- horário da última análise;
- resultado real das ações executadas.

### Critérios de análise
- Não usar somente um percentual fixo para decidir que a RAM precisa ser limpa.
- Considerar memória disponível, pressão/condições observáveis, tendência e estabilidade do dispositivo, dentro das APIs públicas disponíveis.
- Não confundir cache de memória do Android com lixo ou desperdício. O sistema usa RAM livre para cache e pode liberá-la quando necessário.
- Evitar executar limpeza repetitiva sem benefício mensurável.
- Criar limites, cooldown e histerese para impedir que o alerta fique aparecendo e desaparecendo rapidamente.
- Permitir análise manual a qualquer momento.
- Não encerrar launcher, teclado, serviços de acessibilidade, componentes de conectividade, telefonia, áudio, serviços de segurança, serviços essenciais do fabricante ou qualquer componente cuja função não tenha sido comprovadamente identificada como dispensável.

### Resultado da otimização
Exibir:
- situação antes da ação;
- ações realmente executadas;
- ações recusadas ou indisponíveis por limitação do Android;
- situação depois da ação;
- observação de que o Android gerencia automaticamente muitos processos.

Não prometer aumento permanente de RAM nem redução garantida de temperatura.

## 8. Módulo 2 — Limpeza controlada de arquivos

A limpeza deve ser conservadora, transparente e baseada em lista de alvos permitidos.

### Permitido, conforme acesso e validação
- cache e arquivos temporários criados pelo próprio aplicativo;
- arquivos temporários em diretórios que o aplicativo possa acessar legalmente;
- arquivos temporários identificados por regra segura, com prévia e confirmação;
- cache próprio que possa ser removido sem afetar configurações ou dados do usuário.

### Proibido
- fotos, vídeos, músicas, documentos e downloads do usuário;
- pastas DCIM, Pictures, Movies, Music, Documents e Download;
- bancos de dados, preferências, credenciais e dados privados de outros aplicativos;
- diretórios Android/data ou Android/obb de outros aplicativos sem autorização legítima e compatibilidade com as regras do Android;
- arquivos desconhecidos apenas por serem antigos, grandes ou sem extensão;
- qualquer remoção recursiva ampla de armazenamento;
- qualquer limpeza automática sem uma lista explícita de alvos permitidos.

### Fluxo obrigatório
1. Analisar sem apagar.
2. Classificar os candidatos.
3. Exibir categoria, caminho permitido (sem expor dados sensíveis), tamanho e motivo da classificação.
4. Excluir itens não comprovadamente seguros.
5. Mostrar prévia e estimativa de espaço recuperável.
6. Executar somente sobre alvos seguros e autorizados.
7. Registrar resultado e erros.
8. Confirmar que arquivos pessoais e dados de aplicativos não foram tocados.

A primeira versão deve priorizar limpeza do cache e temporários do próprio aplicativo. Qualquer limpeza externa deve ser implementada somente se a API e as permissões permitirem, com escopo limitado e transparência.

## 9. Indicador flutuante da pequena vela

Este recurso é parte importante da experiência do produto.

### Conceito
Uma pequena vela, baseada no ícone oficial que o usuário fornecerá, funcionará como indicador flutuante de manutenção. Deve ser visualmente pequena, elegante, discreta e coerente com a marca NIKA AROMAS.

### Comportamento
- O usuário ativa o recurso nas configurações do aplicativo.
- Explicar por que a permissão “Exibir sobre outros apps” é necessária.
- Abrir a tela oficial de configuração do Android para o usuário conceder a permissão; nunca tentar concedê-la silenciosamente.
- A vela pode permanecer recolhida/discreta quando o estado estiver normal, conforme viabilidade técnica e preferência de configuração.
- Quando houver condição relevante, apresentar estado de atenção por meio da vela.
- Ao tocar na vela, abrir um painel compacto com estado da memória, explicação e botão de análise/otimização.
- Permitir fechar, dispensar ou ocultar temporariamente.
- Não bloquear botões, notificações, navegação ou controles de outros aplicativos.
- Respeitar limites de execução em segundo plano do Android 13.
- Não manter serviço ativo desnecessariamente nem consumir mais RAM do que a função economiza.

### Estados visuais sugeridos
- Normal: vela discreta, sem animação contínua.
- Atenção: indicador visual sutil, sem piscar agressivamente.
- Crítico: destaque moderado e opção de abrir o painel.
- Otimização em andamento: animação curta e leve.
- Concluído: retorno ao estado normal.

Não usar animações permanentes, loops de alta frequência ou monitoramento agressivo.

### Notificações
O alerta flutuante complementa, não substitui automaticamente, notificações. O aplicativo deve respeitar a permissão `POST_NOTIFICATIONS` no Android 13 e explicar quando ela for necessária.

### Segurança e privacidade
- Não capturar tela.
- Não ler conteúdo de outros aplicativos.
- Não usar Accessibility Service para contornar restrições.
- Não coletar dados pessoais.
- Não usar overlay enganoso ou que imite componentes do sistema.

## 10. Identidade visual NIKA AROMAS

Criar uma interface premium, limpa e leve.

Direção inicial:
- fundo claro;
- tipografia legível;
- preto/cinza e detalhes discretos;
- aparência elegante, sem excesso de efeitos;
- botões preferencialmente quadrados ou com cantos pouco arredondados;
- hierarquia visual simples;
- ícone da pequena vela como elemento de identidade.

Não inventar logotipo, slogan, endereço, dados comerciais ou informações institucionais da NIKA AROMAS. Utilizar somente os materiais fornecidos pelo usuário. Se não houver material, manter a marca textual “NIKA AROMAS” e placeholders substituíveis.

O layout deve funcionar no tablet E1035 e se adaptar a diferentes densidades e orientações de tela.

## 11. Arquitetura sugerida

Escolher a arquitetura após a auditoria do ambiente. Se não houver projeto existente e o SDK permitir, preferir:
- Kotlin;
- Android nativo;
- Jetpack Compose ou XML, escolhendo uma única abordagem coerente;
- componentes separados para monitoramento, otimização, limpeza, overlay e notificações;
- WorkManager para tarefas adiáveis, quando adequado;
- serviço em primeiro plano somente se houver justificativa real e compatibilidade com as regras do Android 13;
- persistência local mínima para preferências e histórico resumido.

Separação conceitual:
- `memory`: leitura e avaliação da memória;
- `optimizer`: ações seguras de otimização;
- `cleaner`: análise e limpeza controlada;
- `overlay`: vela flutuante e painel;
- `notifications`: notificações autorizadas;
- `settings`: preferências e permissões;
- `ui`: telas e componentes;
- `audit`: logs técnicos sem dados pessoais.

A arquitetura final deve refletir o projeto real e evitar complexidade desnecessária.

## 12. Segurança, privacidade e proteção contra danos

- Solicitar somente permissões indispensáveis.
- Não solicitar contatos, localização, câmera, microfone ou acesso a fotos sem necessidade demonstrada.
- Não enviar dados para servidores.
- Não incluir analytics, anúncios ou SDKs de rastreamento.
- Não incluir compras, assinaturas ou serviços pagos.
- Não executar comandos shell privilegiados.
- Não apagar arquivos sem prévia e escopo permitido.
- Não registrar nomes de arquivos pessoais em logs.
- Tratar falhas de permissão sem travar o aplicativo.
- Usar dependências gratuitas e verificar licenças.
- Proteger contra execução repetida, corrida, falha parcial e estado inconsistente.
- Não prometer resfriamento físico: o aplicativo pode reduzir atividade própria e orientar o usuário, mas temperatura depende de hardware, carga, ambiente e firmware.

## 13. Plano de execução obrigatório

Executar nesta ordem, sem pular auditorias:

### Fase 0 — Reconhecimento
- Inspecionar Cloud Code, terminal, diretório, SDKs e arquivos.
- Identificar se já existe projeto.
- Criar `ENVIRONMENT_AUDIT.md`.
- Não modificar arquivos preexistentes antes de compreender a estrutura.

### Fase 1 — Pesquisa e viabilidade
- Consultar documentação oficial Android 13.
- Verificar limitações de RAM, encerramento de processos, armazenamento, overlay e notificações.
- Separar funcionalidades possíveis no modo padrão das que exigiriam privilégio.
- Criar `TECHNICAL_RESEARCH.md` e `FEASIBILITY_MATRIX.md`.

### Fase 2 — Especificação
- Definir arquitetura, permissões, telas, estados, fluxos e política de limpeza.
- Criar `IMPLEMENTATION_PLAN.md`.
- Definir critérios objetivos de aceite.

### Fase 3 — Implementação incremental
- Criar/ajustar estrutura.
- Implementar interface.
- Implementar monitoramento de RAM.
- Implementar otimização segura.
- Implementar limpeza controlada.
- Implementar vela flutuante e painel.
- Implementar notificações e configurações.
- Integrar identidade visual NIKA AROMAS.

### Fase 4 — Testes
- Testes unitários de classificação de memória.
- Testes de regras de limpeza com arquivos fictícios.
- Testes que provem que arquivos pessoais ficam fora do escopo.
- Testes de permissões negadas.
- Testes de overlay desativado.
- Testes de notificações desativadas.
- Testes de rotação e diferentes tamanhos de tela.
- Testes de falha e recuperação.
- Testes de consumo de memória e bateria do próprio aplicativo.
- Build debug e, se viável, release.

### Fase 5 — Auditoria independente
Realizar auditorias separadas:
1. segurança e permissões;
2. proteção de arquivos e dados;
3. compatibilidade Android 13/API 33;
4. veracidade das ações de otimização;
5. consumo de RAM, CPU e bateria;
6. experiência de uso e acessibilidade;
7. qualidade do código e dependências.

Corrigir os achados críticos e altos. Reexecutar os testes após as correções.

### Fase 6 — Validação no dispositivo
Se o tablet estiver conectado e ADB/instalação estiverem disponíveis:
- identificar modelo e versão real;
- instalar APK de teste;
- validar permissões e overlay;
- validar monitoramento;
- validar limpeza com arquivos de teste;
- observar estabilidade, consumo e comportamento em segundo plano.

Se não houver dispositivo conectado, não alegar teste físico. Entregar instruções objetivas para instalação e validação manual.

### Fase 7 — Entrega
Entregar:
- código-fonte organizado;
- APK, se a compilação for possível;
- instruções de instalação;
- permissões que o usuário precisará conceder;
- relatório de testes;
- relatório de auditoria;
- limitações reais do Android;
- lista de pendências, se houver.

## 14. Critérios de aceite

O projeto só pode ser considerado concluído quando:

- [ ] O aplicativo compila sem erros.
- [ ] A interface principal apresenta estado real da memória.
- [ ] O botão de otimização executa apenas ações permitidas e informa o resultado real.
- [ ] Não há promessa falsa de encerramento de processos.
- [ ] A limpeza tem prévia e escopo restrito.
- [ ] Fotos, vídeos, documentos, downloads e dados pessoais não são apagados.
- [ ] A vela flutuante funciona quando a permissão é concedida.
- [ ] O aplicativo continua funcional se o usuário negar overlay ou notificações.
- [ ] O aplicativo não depende de root para suas funções básicas.
- [ ] O consumo do próprio aplicativo é medido e mantido baixo.
- [ ] Testes e auditorias foram executados e documentados.
- [ ] As limitações não testadas estão declaradas.
- [ ] O usuário recebe instruções de instalação e uso.

## 15. Arquivos de documentação a manter

Criar e atualizar:
- `ENVIRONMENT_AUDIT.md`
- `TECHNICAL_RESEARCH.md`
- `FEASIBILITY_MATRIX.md`
- `IMPLEMENTATION_PLAN.md`
- `PROJECT_STATUS.md`
- `TEST_REPORT.md`
- `SECURITY_AUDIT.md`
- `USER_GUIDE.md`

Não duplicar documentação desnecessariamente. Se já houver documentos equivalentes, atualizar os existentes e registrar sua localização.

## 16. Matriz de viabilidade inicial

| Recurso | Modo Android comum | Observação |
|---|---|---|
| Ler RAM disponível | Sim, por APIs públicas | Validar no API 33 |
| Mostrar estado da memória | Sim | Não confundir cache com lixo |
| Otimizar o próprio app | Sim | Reduzir consumo e liberar recursos próprios |
| Encerrar qualquer app de terceiros | Não garantido | Restrições do Android |
| Encerrar processos essenciais do sistema | Não | Proibido |
| Limpar cache próprio | Sim | Escopo controlado |
| Limpar arquivos de outros apps | Geralmente restrito | Não contornar Scoped Storage |
| Apagar arquivos pessoais | Não | Proibido |
| Mostrar vela flutuante | Condicional | Requer permissão de overlay |
| Notificação no Android 13 | Condicional | Requer permissão quando aplicável |
| Monitoramento contínuo irrestrito | Não | Respeitar limites de segundo plano |

## 17. Instrução final ao agente

Comece agora pela **Fase 0 — Reconhecimento do ambiente Cloud Code**. Não comece criando telas ou scripts antes de identificar o projeto, as ferramentas e as limitações reais.

Depois prossiga pelas fases em sequência, com autonomia. Não pare para pedir aprovação de decisões técnicas rotineiras. Faça somente perguntas realmente indispensáveis, como solicitar o arquivo oficial da pequena vela quando chegar a hora de integrá-lo.

A prioridade é entregar um aplicativo funcional, honesto sobre o que o Android permite, seguro para os dados do usuário e leve o suficiente para não piorar o problema de memória que pretende resolver.

**Regra de ouro:** nenhuma limpeza destrutiva, nenhum processo essencial encerrado, nenhuma capacidade inventada e nenhum sucesso declarado sem teste.
