addSbtPlugin("org.playframework" % "sbt-plugin" % "3.0.11")
addSbtPlugin("org.foundweekends.giter8" % "sbt-giter8-scaffold" % "0.18.0")
addSbtPlugin("com.github.sbt" % "flyway-sbt" % "10.21.0")
libraryDependencies += "org.postgresql" % "postgresql" % "42.7.3"
libraryDependencies += "org.flywaydb" % "flyway-database-postgresql" % "10.11.0"

