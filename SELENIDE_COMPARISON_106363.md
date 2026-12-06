# Comparação Selenium WebDriver vs. Selenide — US1 a US4 (Nery - 106363)

## Visão Geral

| Critério | Selenium WebDriver (`UserStory1..4` + `UserStoryTest1..4`) | Selenide + Page Factory (`UserStory1..4SelenidePage` + `UserStory1..4SelenideTest`) |
| :--- | :--- | :--- |
| **Gestão do Browser** | Manual (`new ChromeDriver()`, `driver.quit()` em `@BeforeEach`/`@AfterEach`) | Automática via Selenide (`open(...)`, `closeWebDriver()`) |
| **Esperas (Waits)** | Explícitas com `WebDriverWait`, `ExpectedConditions` e pausas manuais | Implícitas e inteligentes nos métodos `.shouldBe(visible)`, `.shouldBe(enabled)`, `.shouldHave(sizeGreaterThan(0))` |
| **Page Factory** | `By` locators com `driver.findElement(...)` | Anotações `@FindBy` com `SelenideElement`, `ElementsCollection` e `page(...)` |
| **Relatórios & Evidências** | Apenas saída padrão JUnit | Integração nativa com **Allure Report** (`AllureSelenide`, `@Epic`, `@Feature`, `@Story`, `@Severity`, screenshots em falha) |
| **Legibilidade e Manutenção** | Código mais verboso com tratamento repetitivo de elementos e esperas | API fluente e concisa, com menos código repetitivo (*boilerplate*) |

## Observações Práticas nas US1–US4

1. **US1 (Definir nickname):** No Selenium foi necessário implementar `visibleElement()` e `WebDriverWait` explícito para aguardar o aparecimento do campo `username` e posteriormente do nickname na sala/menu lateral. No Selenide, `.shouldBe(visible, TIMEOUT).setValue(...)` e `.shouldBe(enabled)` simplificaram as verificações de estado.
2. **US2 (Consultar as regras):** No Selenide, `rulesHeading.shouldBe(visible).scrollIntoView(...)` e `rulesContainer.getText()` substituíram o `ExpectedConditions.visibilityOfElementLocated` e chamadas `JavascriptExecutor` manuais.
3. **US3 (Escolher o modo de jogo):** A verificação dos três botões (`Play with a friend`, `Play vs robot`, `Play online`) ficou mais expressiva e legível com o encadeamento `.shouldBe(visible).shouldBe(enabled)` do Selenide.
4. **US4 (Consultar a classificação):** A validação das listas de jogadores na tabela RANKA e na classificação completa passou a usar `ElementsCollection` com `CollectionCondition.sizeGreaterThan(0)`, eliminando verificações manuais sobre listas vazias.
