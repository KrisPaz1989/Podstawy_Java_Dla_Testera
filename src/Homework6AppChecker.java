// Stwórz klasę bazową app - zawiera pole name i metodę appInfo, dodaj konstruktor do któego przekażesz wartość name
// Stwórz klasępotomne AndroidApp i IphoneApp - zawiera metodę runAndroidApp / runIphoneApp

public class Homework6AppChecker {

    public static void main(String[] args) {

        AndroidApp androidApp = new AndroidApp("Motorola edge 30");
        androidApp.appInfo();
        androidApp.runAndroidApp();


        IphoneApp iphoneApp = new IphoneApp("Iphone 77 S Pro");
        iphoneApp.appInfo();
        iphoneApp.runIphoneApp();
    }
}
