import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pageobjects.MainPage;
import pageobjects.OrderPage;
import pageobjects.RentInfoPage;

import static org.junit.Assert.assertTrue;


@RunWith(Parameterized.class)
public class CreateOrderTest {


    private WebDriver driver;


    private final String userName;
    private final String fullName;
    private final String address;
    private final String phoneNumber;
    private final String undergroundName;
    private final String orderDate;
    private final String orderDuration;
    private final String color;
    private final String comment;
    private static final String MAIN_PAGE_URL = "https://qa-scooter.praktikum-services.ru/";

    public CreateOrderTest(String userName, String fullName, String address, String phoneNumber,
                           String undergroundName, String orderDate, String orderDuration, String color, String comment){
        this.userName = userName;
        this.fullName = fullName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.undergroundName = undergroundName;
        this.orderDate = orderDate;
        this.orderDuration = orderDuration;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getParams() {
        return new Object[][]{
                {"Мария", "Иванова", "Беговая, 10" ,"89991234567", "Пушкинская", "28 июля 2025 г.", "сутки", "чёрный жемчуг","Предупредить за 1 час"},
                {"Петр", "Петров", "Лесная, 10" ,"89992345678", "Тверская", "29 июля 2025 г.", "сутки", "серая безысходность", "Позвонить по телефону"}
        };
    }

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get(MAIN_PAGE_URL);
    }

    // Заказ по верхней кнопке
    @Test
    public void testUpperCreateOrderButton() {
        // Главная страница
        var mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        mainPage.clickOrderButton();

        // Страница заказа
        var orderPage = new OrderPage(driver);
        orderPage.feelOrderForm(userName, fullName, address, phoneNumber, undergroundName);
        orderPage.clickNextButton();

        // Страница аренды
        var rentInfoPage = new RentInfoPage(driver);
        rentInfoPage.fillOrderForm(orderDate, orderDuration, color, comment);
        assertTrue(rentInfoPage.successfullyText());
    }


    @Test
    public void testBottomCreateOrderButton() {
        // Главная страница
        var mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        mainPage.clickOrderButtonLower();

        // Страница заказа
        var orderPage = new OrderPage(driver);
        orderPage.feelOrderForm(userName, fullName, address, phoneNumber, undergroundName);
        orderPage.clickNextButton();

        // Страница аренды
        var rentInfoPage = new RentInfoPage(driver);
        rentInfoPage.fillOrderForm(orderDate, orderDuration, color, comment);
        assertTrue(rentInfoPage.successfullyText());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
