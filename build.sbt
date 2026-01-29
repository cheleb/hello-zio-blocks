val scala3Version = "3.8.1"

lazy val root = project
  .in(file("."))
  .settings(
    name := "Hello ZIO Blocks",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    libraryDependencies += "dev.zio" %% "zio-blocks-schema" % "0.0.14",
    libraryDependencies += "org.scalameta" %% "munit" % "1.2.2" % Test
  )
