package es.instituto.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class ConnectionDB {

  private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();

  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(
        DOTENV.get("DB_URL"),
        DOTENV.get("DB_USER"),
        DOTENV.get("DB_PASS"));
  }

}
