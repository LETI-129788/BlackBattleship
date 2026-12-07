# BlackBattleship

## Vídeo de Demonstração (Selenide & Allure Report)

- 👉 [Ver vídeo de demonstração no YouTube](https://www.youtube.com/watch?v=siwIVZ2mTnI)

## Elementos do Grupo

- Iara Oliveira — 129803
- Diogo Pinheiro — 129788
- Neryvan — 106363

## Product Backlog — Battleship Online

### Descrição do projeto

O Battleship Online é um jogo de batalha naval que permite aos utilizadores jogar contra um robot ou contra outros jogadores através da Internet.

O objetivo é afundar todos os navios adversários antes que o oponente consiga afundar a nossa frota.

### Scrum User Stories

#### Nery — US1 a US4

**US1 — Definir nickname**

Como jogador, quero definir um nickname para ser identificado na plataforma.

Critério de aceitação: O nickname escolhido deve ser apresentado corretamente na interface.

**US2 — Consultar as regras**

Como jogador, quero consultar as regras da batalha naval para compreender o funcionamento do jogo.

Critério de aceitação: As regras devem estar acessíveis e apresentar informação sobre os tabuleiros, navios e ataques.

**US3 — Escolher o modo de jogo**

Como jogador, quero escolher entre os modos de jogo disponíveis para selecionar a experiência pretendida.

Critério de aceitação: A página inicial deve apresentar as opções para jogar contra o robot, com amigos ou online.

**US4 — Consultar a classificação**

Como jogador, quero consultar a classificação de jogadores para conhecer os resultados e posições apresentados pela plataforma.

Critério de aceitação: A secção de classificação deve estar acessível e apresentar os respetivos dados.

#### Pinheiro (129788) — US5 a US8

**US5 — Criar partida com um amigo**

Como jogador, quero criar uma partida privada para poder jogar com um amigo.

Critério de aceitação: Ao selecionar "Play with a friend", deve ser iniciada a criação de uma partida privada.

**US6 — Obter ligação de convite**

Como jogador, quero obter uma ligação para a partida criada para poder convidar outra pessoa.

Critério de aceitação: Deve ser disponibilizada uma ligação de convite para a partida.

**US7 — Entrar numa partida por convite**

Como jogador, quero aceder à ligação recebida para entrar numa partida criada por um amigo.

Critério de aceitação: Uma ligação válida deve permitir aceder à partida correspondente.

**US8 — Procurar adversário online**

Como jogador, quero selecionar a opção de jogar online para encontrar um adversário.

Critério de aceitação: Ao selecionar "Play online", deve ser iniciado o processo de procura de adversário.

#### Iara (129803) — US9 a US12

**US9 — Iniciar partida contra o robot**

Como jogador, quero iniciar uma partida contra o computador para poder jogar individualmente.

Critério de aceitação: Ao selecionar "Play vs robot", deve ser iniciada uma partida contra o robot.

**US10 — Visualizar a frota e o tabuleiro**

Como jogador, quero visualizar os tabuleiros e a frota distribuída automaticamente para acompanhar a partida.

Critério de aceitação: O jogo deve apresentar os tabuleiros de 10x10 e a frota do jogador.

**US11 — Disparar contra uma posição adversária**

Como jogador, quero selecionar uma posição do tabuleiro adversário para tentar atingir um navio.

Critério de aceitação: Ao selecionar uma posição válida, deve ser executado um ataque e atualizado o tabuleiro.

**US12 — Visualizar o resultado de um ataque**

Como jogador, quero visualizar se um disparo acertou ou falhou para acompanhar o estado da batalha.

Critério de aceitação: O jogo deve identificar visualmente os disparos que acertaram num navio e os que falharam.

### Estratégia de testes

As User Stories serão validadas através de testes de aceitação automatizados utilizando Selenium WebDriver, JUnit e o padrão Page Object Model.

Cada membro do grupo será responsável por implementar pelo menos quatro cenários de teste correspondentes às suas User Stories.

Posteriormente, os testes serão adaptados para Selenide e serão gerados relatórios de execução com Allure Report.