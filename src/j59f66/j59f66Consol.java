
package j59f66;

import java.util.Scanner;

public class j59f66Consol {

    static Scanner scanner = new Scanner(System.in);

    public static void Menu() {

        int choice;

        do {
            System.out.println("\n===== JÁTÉKKATALÓGUS =====");
            System.out.println("1. Játékok kezelése");
            System.out.println("2. Értékelések kezelése");
            System.out.println("0. Kilépés");
            System.out.print("Választás: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    GamesMenu();
                    break;

                case 2:
                    ReviewsMenu();
                    break;

                case 0:
                    System.out.println("Kilépés a programból.");
                    break;

                default:
                    System.out.println("Érvénytelen választás!");
            }

        } while (choice != 0);
    }

    public static void GamesMenu() {

        int choice;

        do {
            System.out.println("\n===== JÁTÉKOK KEZELÉSE =====");
            System.out.println("1. Játékok listázása");
            System.out.println("2. Új játék hozzáadása");
            System.out.println("3. Játék módosítása");
            System.out.println("4. Játék törlése");
            System.out.println("5. Keresés műfaj és értékelés alapján");
            System.out.println("0. Vissza a főmenübe");
            System.out.print("Választás: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    j59f66DQL.ReadAllGames();
                    break;

                case 2:
                    AddGameMenu();
                    break;

                case 3:
                    UpdateGameMenu();
                    break;

                case 4:
                    DeleteGameMenu();
                    break;

                case 5:
                    SearchGameMenu();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Érvénytelen választás!");
            }

        } while (choice != 0);
    }

    public static void AddGameMenu() {

        scanner.nextLine();

        System.out.print("Játék neve: ");
        String name = scanner.nextLine();

        System.out.print("Megjelenés dátuma (ÉÉÉÉ-HH-NN): ");
        String releaseDate = scanner.nextLine();

        System.out.print("Ár: ");
        double price = scanner.nextDouble();

        System.out.print("Értékelés: ");
        double rating = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Műfaj: ");
        String genre = scanner.nextLine();

        j59f66DQL.InsertGame(
                name,
                releaseDate,
                price,
                rating,
                genre
        );
    }

    public static void UpdateGameMenu() {

        System.out.print("Módosítandó játék ID-ja: ");
        int id = scanner.nextInt();

        System.out.print("Új ár: ");
        double newPrice = scanner.nextDouble();

        j59f66DQL.UpdateGame(id, newPrice);
    }

    public static void DeleteGameMenu() {

        System.out.print("Törlendő játék ID-ja: ");
        int id = scanner.nextInt();

        System.out.print("Biztosan törölni szeretnéd? (1 = igen, 0 = nem): ");
        int confirm = scanner.nextInt();

        if (confirm == 1) {
            j59f66DQL.DeleteGame(id);
        } else {
            System.out.println("Törlés megszakítva.");
        }
    }

    public static void SearchGameMenu() {

        scanner.nextLine();

        System.out.print("Keresett műfaj: ");
        String genre = scanner.nextLine();

        System.out.print("Minimális értékelés: ");
        double minRating = scanner.nextDouble();

        j59f66DQL.SearchGames(genre, minRating);
    }

    public static void ReviewsMenu() {

        int choice;

        do {
            System.out.println("\n===== ÉRTÉKELÉSEK KEZELÉSE =====");
            System.out.println("1. Értékelések listázása");
            System.out.println("2. Új értékelés hozzáadása");
            System.out.println("3. Értékelés módosítása");
            System.out.println("4. Értékelés törlése");
            System.out.println("5. Keresés játék ID alapján");
            System.out.println("0. Vissza a főmenübe");
            System.out.print("Választás: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    j59f66DQL.ReadAllReviews();
                    break;

                case 2:
                    AddReviewMenu();
                    break;

                case 3:
                    UpdateReviewMenu();
                    break;

                case 4:
                    DeleteReviewMenu();
                    break;

                case 5:
                    SearchReviewMenu();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Érvénytelen választás!");
            }

        } while (choice != 0);
    }

    public static void AddReviewMenu() {

        scanner.nextLine();

        System.out.print("Értékelő neve: ");
        String reviewerName = scanner.nextLine();

        System.out.print("Értékelés dátuma (ÉÉÉÉ-HH-NN): ");
        String reviewDate = scanner.nextLine();

        System.out.print("Pontszám (0-10): ");
        double score = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Vélemény szövege: ");
        String reviewText = scanner.nextLine();

        System.out.print("Játék ID-ja: ");
        int gameId = scanner.nextInt();

        j59f66DQL.InsertReview(
                reviewerName,
                reviewDate,
                score,
                reviewText,
                gameId
        );
    }

    public static void UpdateReviewMenu() {

        System.out.print("Módosítandó értékelés ID-ja: ");
        int reviewId = scanner.nextInt();

        System.out.print("Új pontszám (0-10): ");
        double newScore = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Új véleményszöveg: ");
        String newText = scanner.nextLine();

        j59f66DQL.UpdateReview(
                reviewId,
                newScore,
                newText
        );
    }

    public static void DeleteReviewMenu() {

        System.out.print("Törlendő értékelés ID-ja: ");
        int reviewId = scanner.nextInt();

        System.out.print("Biztosan törölni szeretnéd? (1 = igen, 0 = nem): ");
        int confirm = scanner.nextInt();

        if (confirm == 1) {
            j59f66DQL.DeleteReview(reviewId);
        } else {
            System.out.println("Törlés megszakítva.");
        }
    }

    public static void SearchReviewMenu() {

        System.out.print("Játék ID-ja: ");
        int gameId = scanner.nextInt();

        j59f66DQL.SearchReviewsByGame(gameId);
    }



}
