package drivers;

public class WebdriverSecondTest {

    public static void main(String[] args) {

        WebDriver chrome = new ChromeDriver();
        WebDriver secondChrome = new ChromeDriver();

        WebDriver firefox = new FirefoxDriver();
        WebDriver secondFirefox = new FirefoxDriver();
        WebDriver trhirdFirefox = new FirefoxDriver();

        WebDriver safari = new WebDriver() {
            @Override
            public void get() {
                System.out.println("Opening page by safari");
            }

            @Override
            public void findElementBy() {
                System.out.println("Finding elemenet by safari");
            }
        };

        safari.get();
        safari.findElementBy();
    }
}
