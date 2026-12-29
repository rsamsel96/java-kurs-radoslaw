package pd02;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount[] accounts = new BankAccount[3];
        accounts[0] = new BankAccount("Anna", 1000);
        accounts[1]  = new BankAccount("Bartek", 250);
        accounts[2] = new BankAccount("Celina", 0);

        int option;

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
                case 1 -> printAccounts(accounts);
                case 2 -> depositProcess(accounts, scanner);
                case 3 -> withdrawProcess(accounts, scanner);
                case 4 -> transferProcess(accounts, scanner);
                case 0 -> System.out.println("Koniec programu!");
                default -> System.out.println("Opcja nieprawidłowa.");
            }
        } while (option != 0);
        scanner.close();
    }

// Komunikacja z użytkownikiem i walidacja wprowadzanych danych

    static void printAccounts(BankAccount[] accounts) {
        System.out.println("Lista kont w banku: ");
        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Konto nr " + (i + 1));
            System.out.println("Imię właściciela: " + accounts[i].getOwner());
            System.out.println("Stan konta: " + accounts[i].getBalance() + " ZŁ");
            System.out.println("Ilość operacji: " + accounts[i].getOperationsCount());
        }
    }
    static void depositProcess(BankAccount[] accounts, Scanner scanner){
        System.out.println("Wybierz konto, na które chcesz wpłacić środki: ");
        int index = scanner.nextInt() - 1;

        if (index < 0 || index >= accounts.length) {
            System.out.println("Nieprawidłowy numer konta.");
            return;
        }

        System.out.println("Podaj kwotę, którą chcesz wpłacić: ");
        double amount = scanner.nextDouble();

        if (accounts[index].deposit(amount)){
            System.out.println("Wpłata zakończona sukcesem, aktualne saldo: " + accounts[index].getBalance() + " ZŁ");
        } else {
            System.out.println("Wpłacana kwota jest nieprawidłowa!");
            }
        }

    static void withdrawProcess(BankAccount[] accounts, Scanner scanner) {
        System.out.println("Wybierz konto, z którego chcesz wypłacić środki:  ");
        int index = scanner.nextInt() - 1;

        if (index < 0 || index >= accounts.length) {
            System.out.println("Nieprawidłowy numer konta!");
            return;
        }
        System.out.println("Podaj kwotę, którą chcesz wypłacić: ");
        double amount = scanner.nextDouble();
        if (accounts[index].withdraw(amount)){
            System.out.println("Wypłata zakończona sukcesem, aktualne saldo: " + accounts[index].getBalance() + " ZŁ");
        } else {
            System.out.println("Kwota nieprawidłowa lub brak wystarczających środków na koncie!");
            }
        }

    static void transferProcess(BankAccount[] accounts, Scanner scanner) {
        System.out.println("Podaj numer konta nadawcy: ");
        int sender = scanner.nextInt() - 1;

        System.out.println("Podaj numer konta odbiorcy: ");
        int receiver = scanner.nextInt() - 1;

        if (sender < 0 || sender >= accounts.length || receiver < 0 || receiver >= accounts.length) {
            System.out.println("Nieprawidłowy numer konta!");
            return;
        }
         if (sender == receiver) {
             System.out.println("Nie możesz wykonać przelewu na konto, z którego wysyłasz środki.");
             return;
         }
        System.out.println("Podaj kwotę przelewu: ");
         double amount = scanner.nextDouble();

         if (accounts[sender].transfer(accounts[receiver], amount)) {
             System.out.println("Przelew wykonany pomyślnie, aktualny stan konta \n NADAWCY: \n" + accounts[sender] + "\n ODBIORCY: \n" + accounts[receiver]);
         }  else {
             System.out.println("Brak wystarczających środków lub podana kwota jest nieprawidłowa.");
         }
    }
}