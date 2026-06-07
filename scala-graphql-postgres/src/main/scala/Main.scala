// src/main/scala/Main.scala
import java.sql.{Connection, DriverManager, SQLException}

object Main extends App {

  
  val url = "jdbc:postgresql://localhost:5432/scala_graphql"
  val username = "rey"
  val password = "rey"

  var connection: Connection = null

  try {

    Class.forName("org.postgresql.Driver")
    connection = DriverManager.getConnection(url, username, password)
    
    if (connection != null && !connection.isClosed) {
      println("Successfully connected to the POSTGRES database!")
      // scala.io.StdIn.readLine()
      // Perform database operations here (Statements, Queries, etc.)
    }
  } catch {
    case e: ClassNotFoundException => 
      println(s"POSTGRES JDBC Driver not found on the classpath: ${e.getMessage}")
    case e: SQLException => 
      println(s"Database connection failed: ${e.getMessage}")
  } finally {
    if (connection != null && !connection.isClosed) {
      connection.close()
      println("Database connection closed.")
    }
  }
}
