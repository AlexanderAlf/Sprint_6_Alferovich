package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;

    // Локаторы для вопросов о важном
    private final By questionsSection = By.xpath("//div[contains(@class, 'Home_FourPart')]");
    private final String questionLocator = "//div[@id='accordion__heading-%d']";
    private final String answerLocator = "//div[@id='accordion__panel-%d']/p";

    // Локаторы для кнопок "Заказать"
    private final By topOrderButton = By.xpath("//button[text()='Заказать' and @class='Button_Button__ra12g']");
    private final By bottomOrderButton = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    // Методы для тестов вопросов о важном
    public void scrollToQuestionsSection() {
        WebElement element = driver.findElement(questionsSection);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void clickQuestion(int questionIndex) {
        By question = By.xpath(String.format(questionLocator, questionIndex));
        WebElement questionElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(question));
        questionElement.click();
    }

    public String getAnswerText(int questionIndex) {
        By answer = By.xpath(String.format(answerLocator, questionIndex));
        WebElement answerElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(answer));
        return answerElement.getText();
    }
    public boolean isAnswerDisplayed(int questionIndex) {
        try {
            By answer = By.xpath(String.format(answerLocator, questionIndex));
            WebElement answerElement = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(answer));
            return answerElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Методы для флоу заказа
    public void clickTopOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(topOrderButton));
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        scrollToBottomOrderButton();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(bottomOrderButton));
        driver.findElement(bottomOrderButton).click();
    }

    public void scrollToBottomOrderButton() {
        WebElement bottomButton = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", bottomButton);
    }
}