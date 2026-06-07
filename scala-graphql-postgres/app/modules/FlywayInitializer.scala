package modules

import javax.inject._
import org.flywaydb.core.Flyway
import play.api.Configuration

@Singleton
class FlywayInitializer @Inject()(config: Configuration) {
  val flyway = Flyway.configure()
    .dataSource(
      "jdbc:postgresql://localhost:5432/scala_graphql", 
      "rey", 
      "rey"
    )
    // If using standard resources folder, default location is "db/migration"
    .locations("db/migration") 
    .load()

  flyway.migrate()
}
