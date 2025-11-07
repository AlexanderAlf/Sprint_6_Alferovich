package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы для первого экрана заказа
    private final By firstNameField = By.xpath("/html/body/div/div/div[2]/div[2]/div[1]/input");
    private final By lastNameField = By.xpath("/html/body/div/div/div[2]/div[2]/div[2]/input");
    private final By addressField = By.xpath("/html/body/div/div/div[2]/div[2]/div[3]/input");
    private final By metroStationField = By.xpath("/html/body/div/div/div[2]/div[2]/div[4]/div/div/input");
    private final By phoneField = By.xpath("/html/body/div/div/div[2]/div[2]/div[5]/input");
    private final By nextButton = By.xpath("/html/body/div/div/div[2]/div[3]/button");

    // Локаторы для второго экрана заказа
    private final By deliveryDateField = By.xpath("/html/body/div/div/div[2]/div[2]/div[1]/div/div/input");
    private final By calendarDate = By.xpath("/html/body/div/div/div[2]/div[2]/div[1]/div[2]/div[2]/div/div/div[2]/div[2]/div[2]/div[6]");
    private final By rentalPeriodField = By.xpath("/html/body/div/div/div[2]/div[2]/div[2]/div/div[1]");
    private final By rentalPeriodOption = By.xpath("/html/body/div/div/div[2]/div[2]/div[2]/div[2]/div[2]");
    private final By blackColorCheckbox = By.xpath("/html/body/div/div/div[2]/div[2]/div[3]/label[1]/input");
    private final By greyColorCheckbox = By.xpath("/html/body/div/div/div[2]/div[2]/div[3]/label[2]/input");
    private final By commentField = By.xpath("/html/body/div/div/div[2]/div[2]/div[4]/input");
    private final By orderButton = By.xpath("/html/body/div/div/div[2]/div[3]/button[2]");

    // Локаторы для модального окна подтверждения (кнопка "Да", где модалка "Вы уверены?")
    private final By confirmYesButton = By.xpath("/html/body/div/div/div[2]/div[5]/div[2]/button[2]");

    // Локатор для успешного заказа (кнопка "Посмотреть статус заказа")
    private final By successOrderButton = By.xpath("/html/body/div/div/div[2]/div[5]/div[2]/button");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void waitForOrderFormLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField));
    }

    public void fillFirstStep(String firstName, String lastName, String address, String metroStation, String phone) {
        // Заполняем поле Имя
        WebElement firstNameElement = wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
        firstNameElement.clear();
        firstNameElement.sendKeys(firstName);

        // Заполняем поле Фамилия
        WebElement lastNameElement = driver.findElement(lastNameField);
        lastNameElement.clear();
        lastNameElement.sendKeys(lastName);

        // Заполняем поле Адрес
        WebElement addressElement = driver.findElement(addressField);
        addressElement.clear();
        addressElement.sendKeys(address);

        // Выбираем станцию метро
        WebElement metroElement = driver.findElement(metroStationField);
        metroElement.clear();
        metroElement.sendKeys(metroStation);
        // Ждем появления вариантов и выбираем первый
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class, 'select-search__select')]//button")));
        metroElement.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

        // Заполняем поле Телефон
        WebElement phoneElement = driver.findElement(phoneField);
        phoneElement.clear();
        phoneElement.sendKeys(phone);
    }
    public void clickNextButton() {
        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextBtn);
    }

    public void waitForSecondStepLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateField));
        wait.until(ExpectedConditions.visibilityOfElementLocated(rentalPeriodField));
    }

    public void fillSecondStep(String deliveryDate, String rentalPeriod, String scooterColor, String comment) {
        // Заполняем дату доставки - кликаем на поле, чтобы выпал календарь
        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(deliveryDateField));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", dateField);
        dateField.click();

        // Выпал календарь - выбираем дату
        WebElement dateToSelect = wait.until(ExpectedConditions.elementToBeClickable(calendarDate));
        dateToSelect.click();

        // Выбор срока аренды
        WebElement rentalPeriodElement = driver.findElement(rentalPeriodField);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", rentalPeriodElement);
        rentalPeriodElement.click();

        WebElement rentalOption = wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodOption));
        rentalOption.click();

        // Выбор цвета самоката
        if ("black".equals(scooterColor)) {
            WebElement blackCheckbox = driver.findElement(blackColorCheckbox);
            if (!blackCheckbox.isSelected()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", blackCheckbox);
            }
        } else if ("grey".equals(scooterColor)) {
            WebElement greyCheckbox = driver.findElement(greyColorCheckbox);
            if (!greyCheckbox.isSelected()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", greyCheckbox);
            }
        }

        // комментарий
        WebElement commentElement = driver.findElement(commentField);
        commentElement.clear();
        commentElement.sendKeys(comment);
    }
    public void clickOrderButton() {
        WebElement orderBtn = wait.until(ExpectedConditions.elementToBeClickable(orderButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", orderBtn);
        orderBtn.click();
    }

    public void confirmOrder() {
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmYesButton));
        confirmBtn.click();
    }

    public boolean isOrderSuccess() {
        try {
            WebElement successButton = wait.until(ExpectedConditions.visibilityOfElementLocated(successOrderButton));
            return successButton.isDisplayed() && successButton.getText().contains("Посмотреть статус");
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessButtonText() {
        WebElement successButton = wait.until(ExpectedConditions.visibilityOfElementLocated(successOrderButton));
        return successButton.getText();
    }

    // Метод для проверки модалки подтверждения
    private final By confirmationModal = By.xpath("/html/body/div/div/div[2]/div[5]/div[2]");

    public boolean isConfirmationModalDisplayed() {
        try {
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationModal));
            return modal.isDisplayed() && modal.getText().contains("Хотите оформить заказ?");
        } catch (Exception e) {
            return false;
        }
    }
}