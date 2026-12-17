package pd01;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] owners = {"Anna", "Bartek", "Celina"};
        double[] balances = {1000, 250, 0};
        int option;


        // Wykorzystuję pętle do-while, aby menu było cały czas widoczne oraz blok tekstu, aby ograniczyć ilośc println'ów, można by tu jeszcze dać metodę z wyświetlaniem menu printOptions, byłoby czytelniej w main
        do {
            System.out.println("""
                    - MENU -
                    1. Wyświetl wszystkie konta
                    2. Wpłata środków
                    3. Wypłata środków
                    4. Przelew z konta na konto
                    0. Zakończ program
                    
                    Wybierz opcję: 
                    """);

            option = scanner.nextInt();

            switch (option) {
                case 1 -> printAccounts(owners, balances);
                case 2 -> deposit(balances, scanner);
                case 3 -> withdraw(balances, scanner);
                case 4 -> transfer(balances, scanner);
                case 0 -> System.out.println("Koniec programu!");
                default -> System.out.println("Opcja nieprawidłowa.");
            }
        } while (option != 0);
        scanner.close();

    }
/* metody Static - przekazuję w argumentach dostęp do tablic i scannera z main
   w ifach zabezpieczenia przed podaniem błędnej liczby
 */

    static void printAccounts(String[] owners, double[] balances) {
        System.out.println("Lista kont w banku: ");
        for (int i = 0; i < owners.length; i++) {
            System.out.println("Konto nr " + (i + 1));
            System.out.println("Imię właściciela: " + owners[i]);
            System.out.println("Stan konta: " + balances[i]);
        }
    }
    static void deposit(double[] balances, Scanner scanner){
        System.out.println("Wybierz konto, na które chcesz wpłacić środki: ");
        int index = scanner.nextInt() - 1; // -1 ponieważ indexy liczymy od 0

        if (index < 0 || index >= balances.length) {
            System.out.println("Nieprawidłowy numer konta.");
            return;
        }

        System.out.println("Podaj kwotę, którą chcesz wpłacić: ");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            balances[index] += amount;
            System.out.println("Wpłata zakończona sukcesem, aktualny stan konta to: " + balances[index]);
        } else {
            System.out.println("Kwota nieprawidłowa.");
        }

    }

    static void withdraw(double[] balances, Scanner scanner) {
        System.out.println("Wybierz konto, z którego chcesz wypłacić środki:  ");
        int index = scanner.nextInt() - 1;

        if (index < 0 || index >= balances.length) {
            System.out.println("Nieprawidłowy numer konta!");
            return;
        }
        System.out.println("Podaj kwotę do wpłaty: ");
        double amount = scanner.nextDouble();

        if (amount <0) {
            System.out.println("Kwota nieprawidłowa, nie może być ujemna!");
        } else if (amount > balances[index]) {
            System.out.println("Brak wystarczających środków");
        } else {
            balances[index] -= amount;
            System.out.println("Wypłata zakończona sukcesem, aktualny stan konta to: " + balances[index]);
        }
    }

    static void transfer(double[] balances, Scanner scanner) {
        System.out.println("Podaj numer konta nadawcy: ");
        int sender = scanner.nextInt() - 1;

        System.out.println("Podaj numer konta odbiorcy: ");
        int receiver = scanner.nextInt() - 1;

        if (sender < 0 || sender >= balances.length || receiver < 0 || receiver >= balances.length) {
            System.out.println("Nieprawidłowy numer konta!");
            return;
        }
         if (sender == receiver) {
             System.out.println("Nie możesz wykonać przelewu na konto, z którego wysyłasz środki.");
             return;
         }
        System.out.println("Podaj kwotę przelewu: ");
         double amount = scanner.nextDouble();

         if (amount <= 0) {
             System.out.println("Kwota nieprawidłowa.");
         } else if (amount > balances[sender]) {
             System.out.println("Brak wystarczającej ilości środków na koncie.");
         } else {
             balances[sender] -= amount;
             balances[receiver] += amount;

             System.out.println("Przelew wykonany pomyślnie, aktualny stan konta nadawcy: " + balances[sender] + " , odbiorcy: " + balances[receiver]);
         }
    }

}
