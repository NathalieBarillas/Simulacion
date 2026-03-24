package automation;

import java.time.Duration;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Simulacion {

	private WebDriver driver;
	private WebDriverWait wait;

	@Before
	public void SetUp() {
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		System.setProperty("webdriver.chrome.driver","/Users/nathaliebarillas/eclipse-workspace/CalidadSoftwareSimulacion/src/test/resources/Driver/chromedriver");
		driver = new ChromeDriver(co);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
	}

	@Test
	public void Prueba1() {
		WebElement btnSignUpMenu = wait.until(ExpectedConditions.elementToBeClickable(By.id("signin2")));

		if (btnSignUpMenu.isDisplayed() && btnSignUpMenu.isEnabled()) {

			btnSignUpMenu.click();

			WebElement txtUserName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
			WebElement txtPass = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
			WebElement btnSignUp = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Sign up']")));

			txtUserName.sendKeys("nathaliebarillas");
			txtPass.sendKeys("ufide");
			btnSignUp.click();

			System.out.print("Registro de usuario correcto");

		}

		else {
			System.out.print("El elemento no está visible");
		}
	}

	@Test
	public void Prueba2() {

		WebElement btnLoginMenu = wait.until(ExpectedConditions.elementToBeClickable(By.id("login2")));

		if (btnLoginMenu.isDisplayed() && btnLoginMenu.isEnabled()) {

			btnLoginMenu.click();

			WebElement txtUserName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
			WebElement txtPass = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
			WebElement btnLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Log in']")));

			txtUserName.sendKeys("nathaliebarillas");
			txtPass.sendKeys("ufide");
			btnLogin.click();

			System.out.print("Inicio de sesión correcto");

		}

		else {
			System.out.print("El elemento no se encuentra visible");
		}
	}

	@Test
	public void Prueba3() {

		WebElement btnMonitors = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Monitors']")));

		if (btnMonitors.isDisplayed() && btnMonitors.isEnabled()) {

			btnMonitors.click();

			WebElement producto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Apple monitor 24')]")));

			if (producto.isDisplayed()) {

				producto.click();

				WebElement precio = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[@class='price-container']")));

				if (precio.isDisplayed()) {
					System.out.print("Los productos y precios se muestran correctamente");
				}

				else {
					System.out.print("No se muestra el precio");
				}

			}

			else {
				System.out.print("No se muestran productos");
			}

		}

		else {
			System.out.print("La categoría no se encuentra disponible");
		}
	}

	@Test
	public void Prueba4() {

		WebElement btnContact = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Contact']")));

		if (btnContact.isDisplayed() && btnContact.isEnabled()) {

			btnContact.click();

			WebElement txtEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-email")));
			WebElement txtName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-name")));
			WebElement txtMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message-text")));
			WebElement btnSendMessage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Send message']")));

			txtEmail.sendKeys("");
			txtName.sendKeys("Nathalie");
			txtMessage.sendKeys("Duda sobre producto");
			btnSendMessage.click();

			System.out.print("El sistema permitió enviar el formulario sin validar los datos");

		}

		else {
			System.out.print("La opción Contact no está disponible");
		}
	}

	@Test
	public void Prueba5() {

		WebElement producto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Nokia lumia 1520')]")));

		if (producto.isDisplayed() && producto.isEnabled()) {

			producto.click();

			WebElement btnAddToCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']")));

			btnAddToCart.click();

			System.out.print("Se agregó el producto al carrito");

		}

		else {
			System.out.print("El producto no se encuentra");
		}
	}

	@Test
	public void Prueba6() {

		WebElement productoHome = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Nexus 6')]")));
		productoHome.click();

		WebElement btnAddToCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']")));
		btnAddToCart.click();

		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();

		WebElement btnCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
		btnCart.click();

		WebElement productoCarrito = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='Nexus 6']")));

		if (productoCarrito.isDisplayed()) {
			System.out.print("El producto se encuentra en el carrito correctamente");
		}

		else {
			System.out.print("El producto no se encuentra en el carrito");
		}
	}

	@Test
	public void Prueba7() {
		WebElement btnCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
		btnCart.click();

		WebElement btnPlaceOrder = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Place Order']")));
		btnPlaceOrder.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));

		driver.findElement(By.id("name")).sendKeys("Nathalie Barillas");
		driver.findElement(By.id("country")).sendKeys("Costa Rica");
		driver.findElement(By.id("city")).sendKeys("San Jose");
		driver.findElement(By.id("card")).sendKeys("65788964356789");
		driver.findElement(By.id("month")).sendKeys("03");
		driver.findElement(By.id("year")).sendKeys("2026");

		WebElement btnPurchase = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Purchase']")));
		btnPurchase.click();

		WebElement mensaje = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Thank you for your purchase!')]")));

		if (mensaje.isDisplayed()) {
			System.out.print("El sistema permite hacer pagos sin productos en el carrito");
		}

		else {
			System.out.print("El sistema bloqueó la compra");
		}
	}

	@After
	public void after() {
		// driver.quit();
	}
}