package drivers;

public enum DriverType {

    CHROME("chrome", "/src/resources/chromdriver.exe"),
    FIREFOX("firefox", "/src/resources/firefox.exe");

    String name;
    String path;

    DriverType(String name, String path) {
        this.name = name;
        this.path = path;
    }

}
