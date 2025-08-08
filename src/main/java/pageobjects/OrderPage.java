package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OrderPage {

    // Веб-драйвер

    private final WebDriver driver;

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
