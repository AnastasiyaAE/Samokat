package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OrderPage {

    // Веб-драйвер

    private final WebDriver driver;

    // Локаторы для вопросов
    public final String question_0 = "accordion__heading-0";
    public final String question_1 = "accordion__heading-1";
    public final String question_2 = "accordion__heading-2";
    public final String question_3 = "accordion__heading-3";
    public final String question_4 = "accordion__heading-4";
    public final String question_5 = "accordion__heading-5";
    public final String question_6 = "accordion__heading-6";
    public final String question_7 = "accordion__heading-7";


    // Локаторы для ответов
    private final By answer_0 = By.id("accordion__panel-0");
    private final By answer_1 = By.id("accordion__panel-1");
    private final By answer_2 = By.id("accordion__panel-2");
    private final By answer_3 = By.id("accordion__panel-3");
    private final By answer_4 = By.id("accordion__panel-4");
    private final By answer_5 = By.id("accordion__panel-5");
    private final By answer_6 = By.id("accordion__panel-6");
    private final By answer_7 = By.id("accordion__panel-7");


    // Локаторы для страницы заказа
    private final By namePlaceholder = By.xpath("//input[@placeholder='* Имя']");
    private final By fullNamePlaceholder = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressPlaceholder = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By phoneNumberPlaceholder = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By undergroundPlaceholder = By.xpath("//input[@placeholder='* Станция метро']");
    private final By undergroundList = By.className("select-search__select");
    private final By nextButton = By.xpath(".//button[text()='Далее']");



    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    // Заполнение формы заказа

    public void feelOrderForm(String userName, String fullName, String address, String phoneNumber, String undergroundName){
        driver.findElement(namePlaceholder).sendKeys(userName);
        driver.findElement(fullNamePlaceholder).sendKeys(fullName);
        driver.findElement(addressPlaceholder).sendKeys(address);
        driver.findElement(phoneNumberPlaceholder).sendKeys(phoneNumber);
        driver.findElement(undergroundPlaceholder).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(undergroundList));

        driver.findElement(By.xpath(".//*[text()='"+undergroundName+"']")).click();
    }

    // Нажать на кнопку "Далее"

    public void clickNextButton(){
        driver.findElement(nextButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("root")));
    }
}
