name := "scala-graphql-postgres"
organization := "com.graphql"
version := "1.0-SNAPSHOT"
scalaVersion := "2.13.18"
val flywayVersion = "12.7.0"
val SlickVersion = "3.5.1"
val CalibanVersion = "3.0.0"

// lazy val root = (project in file(".")).enablePlugins(PlayScala)

libraryDependencies ++= Seq(
      guice,
      "com.typesafe.slick" %% "slick"          % SlickVersion,
      "com.typesafe.slick" %% "slick-hikaricp" % SlickVersion,  

      "com.github.ghostdogpr"  %% "caliban"            % CalibanVersion,
      "com.github.ghostdogpr"  %% "caliban-pekko-http" % CalibanVersion,
      // "com.github.ghostdogpr"  %% "caliban-play" % CalibanVersion,

      "org.apache.pekko"       %% "pekko-actor-typed"          % "1.2.0",
      "org.apache.pekko"       %% "pekko-serialization-jackson" % "1.2.0",

      "org.playframework"      %% "play-slick" % "6.1.0",
      "org.scalatestplus.play" %% "scalatestplus-play"         % "7.0.2" % Test,
      "org.postgresql"          % "postgresql"                 % "42.7.4",
      "org.flywaydb"            % "flyway-core"                % flywayVersion,
      "org.flywaydb"            % "flyway-database-postgresql" % flywayVersion,    
      "org.mindrot"             % "jbcrypt"                    % "0.4",
      "com.fasterxml.jackson.module" %% "jackson-module-scala" % "2.15.2",
      "com.github.jwt-scala"   %% "jwt-circe"                  % "10.0.0",
      "io.circe"               %% "circe-generic"              % "0.14.9",
      "com.google.zxing"        % "core"                       % "3.5.3",
      "com.google.zxing"        % "javase"                     % "3.5.3",
      "org.typelevel"          %% "cats-effect"                % "3.5.4",
      "dev.samstevens.totp"     % "totp"                       % "1.7.1",
      "commons-io"              % "commons-io"                 % "2.16.1"
)


// Flyway Configuration settings
enablePlugins(FlywayPlugin)

flywayLocations := Seq("filesystem:src/main/resources/db/migration")
flywayUrl       := "jdbc:postgresql://localhost:5432/scala_graphql"
flywayUser := "rey"
flywayPassword := "rey"
