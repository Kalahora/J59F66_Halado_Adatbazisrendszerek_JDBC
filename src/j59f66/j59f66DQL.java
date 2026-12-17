package j59f66;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class j59f66DQL {
    final static String url = "jdbc:sqlite:J59F66JDBC.db";

    public static Connection Connect() {
        Connection conn = null;

        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(url);
            java.sql.Statement stmt = conn.createStatement();
            stmt.execute("PRAGMA foreign_keys = ON");
            stmt.close();
            System.out.println("Sikeres SQLite kapcsolat!");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite driver nem található!");
        } catch (SQLException e) {
            System.out.println("Adatbázis kapcsolódási hiba: " + e.getMessage());
        }

        return conn;
    }

    public static void DisConnect(Connection conn) {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("Adatbázis kapcsolat lezárva!");
            }
        } catch (SQLException e) {
            System.out.println("Kapcsolat lezárási hiba: " + e.getMessage());
        }
    }


    public static void CreateTables() {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.Statement stmt = conn.createStatement();

                String sqlGames = "CREATE TABLE IF NOT EXISTS games (" +
                        "game_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "game_name TEXT NOT NULL, " +
                        "release_date TEXT, " +
                        "price REAL, " +
                        "rating REAL, " +
                        "genre TEXT)";

                stmt.executeUpdate(sqlGames);

                String sqlReviews = "CREATE TABLE IF NOT EXISTS game_reviews (" +
                        "review_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "reviewer_name TEXT NOT NULL, " +
                        "review_date TEXT, " +
                        "score REAL, " +
                        "review_text TEXT, " +
                        "game_id INTEGER, " +
                        "FOREIGN KEY (game_id) REFERENCES games(game_id))";

                stmt.executeUpdate(sqlReviews);

                System.out.println("Táblák sikeresen létrehozva!");

                stmt.close();
            } catch (SQLException e) {
                System.out.println("Táblalétrehozási hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void InsertGame(String name, String releaseDate,
                                  double price, double rating, String genre) {

        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "INSERT INTO games (game_name, release_date, price, rating, genre) " +
                                "VALUES (?, ?, ?, ?, ?)");

                pstmt.setString(1, name);
                pstmt.setString(2, releaseDate);
                pstmt.setDouble(3, price);
                pstmt.setDouble(4, rating);
                pstmt.setString(5, genre);

                pstmt.executeUpdate();

                System.out.println("Játék sikeresen hozzáadva!");

                pstmt.close();
            } catch (SQLException e) {
                System.out.println("Játék hozzáadási hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void ReadAllGames() {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.Statement stmt = conn.createStatement();

                String sql = "SELECT * FROM games";

                java.sql.ResultSet rs = stmt.executeQuery(sql);

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("game_id"));
                    System.out.println("Játék neve: " + rs.getString("game_name"));
                    System.out.println("Megjelenés: " + rs.getString("release_date"));
                    System.out.println("Ár: " + rs.getDouble("price"));
                    System.out.println("Értékelés: " + rs.getDouble("rating"));
                    System.out.println("Műfaj: " + rs.getString("genre"));
                    System.out.println("-------------------------");
                }

                rs.close();
                stmt.close();

            } catch (SQLException e) {
                System.out.println("Lekérdezési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void UpdateGame(int id, double newPrice) {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "UPDATE games SET price = ? WHERE game_id = ?");

                pstmt.setDouble(1, newPrice);
                pstmt.setInt(2, id);

                int rows = pstmt.executeUpdate();

                if (rows > 0) {
                    System.out.println("Játék ára sikeresen módosítva!");
                } else {
                    System.out.println("Nem található ilyen játék!");
                }

                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Módosítási hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void DeleteGame(int id) {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "DELETE FROM games WHERE game_id = ?");

                pstmt.setInt(1, id);

                int rows = pstmt.executeUpdate();

                if (rows > 0) {
                    System.out.println("Játék sikeresen törölve!");
                } else {
                    System.out.println("Nem található ilyen játék!");
                }

                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Törlési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void SearchGamesByGenre(String genre) {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "SELECT * FROM games WHERE genre = ?");

                pstmt.setString(1, genre);

                java.sql.ResultSet rs = pstmt.executeQuery();

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("game_id"));
                    System.out.println("Játék neve: " + rs.getString("game_name"));
                    System.out.println("Műfaj: " + rs.getString("genre"));
                    System.out.println("Ár: " + rs.getDouble("price"));
                    System.out.println("-------------------------");
                }

                rs.close();
                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Keresési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void SearchGames(String genre, double minRating) {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "SELECT * FROM games WHERE genre = ? AND rating >= ?");

                pstmt.setString(1, genre);
                pstmt.setDouble(2, minRating);

                java.sql.ResultSet rs = pstmt.executeQuery();

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("ID: " + rs.getInt("game_id"));
                    System.out.println("Játék neve: " + rs.getString("game_name"));
                    System.out.println("Műfaj: " + rs.getString("genre"));
                    System.out.println("Értékelés: " + rs.getDouble("rating"));
                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("Nincs a feltételeknek megfelelő játék.");
                }

                rs.close();
                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Keresési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void InsertReview(String reviewerName, String reviewDate,
                                    double score, String reviewText, int gameId) {

        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "INSERT INTO game_reviews " +
                                "(reviewer_name, review_date, score, review_text, game_id) " +
                                "VALUES (?, ?, ?, ?, ?)");

                pstmt.setString(1, reviewerName);
                pstmt.setString(2, reviewDate);
                pstmt.setDouble(3, score);
                pstmt.setString(4, reviewText);
                pstmt.setInt(5, gameId);

                pstmt.executeUpdate();

                System.out.println("Értékelés sikeresen hozzáadva!");

                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Értékelés hozzáadási hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }
    public static void ReadAllReviews() {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.Statement stmt = conn.createStatement();

                String sql = "SELECT * FROM game_reviews";

                java.sql.ResultSet rs = stmt.executeQuery(sql);

                while (rs.next()) {
                    System.out.println("Értékelés ID: " + rs.getInt("review_id"));
                    System.out.println("Értékelő: " + rs.getString("reviewer_name"));
                    System.out.println("Dátum: " + rs.getString("review_date"));
                    System.out.println("Pontszám: " + rs.getDouble("score"));
                    System.out.println("Vélemény: " + rs.getString("review_text"));
                    System.out.println("Játék ID: " + rs.getInt("game_id"));
                    System.out.println("-------------------------");
                }

                rs.close();
                stmt.close();

            } catch (SQLException e) {
                System.out.println("Értékelés lekérdezési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void SearchReviewsByGame(int gameId) {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "SELECT * FROM game_reviews WHERE game_id = ?");

                pstmt.setInt(1, gameId);

                java.sql.ResultSet rs = pstmt.executeQuery();

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Értékelés ID: " + rs.getInt("review_id"));
                    System.out.println("Értékelő: " + rs.getString("reviewer_name"));
                    System.out.println("Pontszám: " + rs.getDouble("score"));
                    System.out.println("Vélemény: " + rs.getString("review_text"));
                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("Ehhez a játékhoz nem található értékelés.");
                }

                rs.close();
                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Keresési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void UpdateReview(int reviewId, double newScore,
                                    String newText) {

        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "UPDATE game_reviews SET score = ?, review_text = ? " +
                                "WHERE review_id = ?");

                pstmt.setDouble(1, newScore);
                pstmt.setString(2, newText);
                pstmt.setInt(3, reviewId);

                int rows = pstmt.executeUpdate();

                if (rows > 0) {
                    System.out.println("Értékelés sikeresen módosítva!");
                } else {
                    System.out.println("Nem található ilyen értékelés!");
                }

                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Értékelés módosítási hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }

    public static void DeleteReview(int reviewId) {
        Connection conn = Connect();

        if (conn != null) {
            try {
                java.sql.PreparedStatement pstmt = conn.prepareStatement(
                        "DELETE FROM game_reviews WHERE review_id = ?");

                pstmt.setInt(1, reviewId);

                int rows = pstmt.executeUpdate();

                if (rows > 0) {
                    System.out.println("Értékelés sikeresen törölve!");
                } else {
                    System.out.println("Nem található ilyen értékelés!");
                }

                pstmt.close();

            } catch (SQLException e) {
                System.out.println("Értékelés törlési hiba: " + e.getMessage());
            } finally {
                DisConnect(conn);
            }
        }
    }


}
