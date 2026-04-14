import java.util.Scanner;

public class SwitchStringPrimer {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Unesi dan u nedelji: ");
        System.out.println("Test");
        System.out.println("Test");
        System.out.println("Test");
        System.out.println("Test");
        System.out.println("Test");
        String dan = scanner.nextLine().toLowerCase(); // pretvaramo u mala slova radi lakšeg poređenja

        switch (dan) {
            case "ponedeljak":
                System.out.println("Prvi dan radne nedelje.");
                break;
            case "utorak":
                System.out.println("Drugi dan radne nedelje.");
                break;
            case "sreda":
                System.out.println("Treći dan radne nedelje.");
                break;
            case "četvrtak":
                System.out.println("Četvrti dan radne nedelje.");
                break;
            case "petak":
                System.out.println("Poslednji radni dan!");
                break;
            case "subota":
            case "nedelja":
                System.out.println("Vikend je! Odmor!");
                break;
            default:
                System.out.println("Nepoznat dan, proveri molim te unos.");
        }

        scanner.close();
    }
}


