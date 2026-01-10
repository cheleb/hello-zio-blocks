val scala3Version = "3.7.4"

lazy val root = project
  .in(file("."))
  .settings(
    name := "Hello ZIO Blocks",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    libraryDependencies += "dev.zio" %% "zio-blocks-schema" % "0.0.10",
    libraryDependencies += "org.scalameta" %% "munit" % "1.0.0" % Test
  )
