package dataprovider;

import org.testng.annotations.DataProvider;

public class CheckoutDataProvider {

    @DataProvider(name = "missingCheckoutFields")
    public static Object[][] missingCheckoutFields() {

        return new Object[][] {

                {"", "Khan", "411014",
                        "Error: First Name is required"},

                {"Salman", "", "411014",
                        "Error: Last Name is required"},

                {"Hamid", "Sheikh", "",
                        "Error: Postal Code is required"}
        };
    }
}