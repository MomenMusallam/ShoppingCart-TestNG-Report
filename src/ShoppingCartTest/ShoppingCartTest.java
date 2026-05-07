package ShoppingCartTest;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Arrays;

public class ShoppingCartTest {

    ArrayList<String> cart = new ArrayList<>(
            Arrays.asList("Laptop", "Mouse", "Keyboard")
    );

    @Test(priority = 1)
    public void checkCartSize() {

        Reporter.log("Checking cart size...", true);

        Assert.assertEquals(cart.size(), 3);

        Reporter.log("Cart contains 3 items successfully", true);
    }

    @Test(priority = 2)
    public void checkProductExists() {

        Reporter.log("Checking if Laptop exists in cart...", true);

        Assert.assertTrue(cart.contains("Laptop"));

        Reporter.log("Laptop found in cart", true);
    }

    @Test(priority = 3)
    public void addNewProduct() {

        Reporter.log("Adding Headphones to cart...", true);

        cart.add("Headphones");

        Assert.assertEquals(cart.size(), 4);

        Reporter.log("Headphones added successfully", true);
    }

    @Test(priority = 4)
    public void removeProduct() {

        Reporter.log("Removing Mouse from cart...", true);

        cart.remove("Mouse");

        Assert.assertFalse(cart.contains("Mouse"));

        Reporter.log("Mouse removed successfully", true);
    }

}
