package co.com.certification.userinterface;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;


@DefaultUrl("https://www.saucedemo.com/")
public class SauceDemoPage extends PageObject {

    public static final Target LOGIN_BUTTON = Target.the("button that allows us to log in after completing the form")
            .located(By.id("login-button"));
    public static final Target INPUT_USERNAME = Target.the("where do we write the username")
            .located(By.id("user-name"));
    public static final Target INPUT_PASSWORD = Target.the("where do we write the password")
            .located(By.id("password"));

}
