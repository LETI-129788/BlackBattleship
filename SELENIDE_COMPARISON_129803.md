# Comparação Selenium WebDriver vs Selenide — US9 a US12

| Aspeto | Selenium WebDriver | Selenide |
|---|---|---|
| Navegador | ChromeDriver explícito e quit() | open() e closeWebDriver() |
| Page Object | By e WebDriverWait | @FindBy, SelenideElement e page() (Page Factory) |
| Esperas | ExpectedConditions e WebDriverWait | shouldBe e Wait() |
| Disparo | JavascriptExecutor e verificação do DOM | executeJavaScript e Wait(), com a lógica validada no cenário Java US12 |
| Relatório | JUnit e integração Allure do Maven | JUnit, Allure e listener AllureSelenide |

As duas versões separam as operações da página das asserções JUnit. A versão Selenide organiza as páginas-objeto no subpacote `selenide.pages` e os testes no pacote `selenide`. As esperas de interface são mais concisas em Selenide. Para a interação com o tabuleiro, ambas precisam de tratar a estrutura SVG e os turnos do jogo. A US12 procura um marcador visível de acerto ou falha na posição atacada, não apenas uma alteração genérica de classe. Os resultados de execução da versão Selenide devem ser confirmados no relatório Allure; esta comparação é estrutural, não uma medição de desempenho.
