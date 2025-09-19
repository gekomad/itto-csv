name := "itto-csv"

version      := "2.1.3"
organization := "com.github.gekomad"

scalaVersion := "3.9.0"

val fs2Version = "3.16.0"

libraryDependencies += "com.github.gekomad" %% "scala-regex-collection" % "2.0.2"
libraryDependencies += "co.fs2"             %% "fs2-core"               % fs2Version
libraryDependencies += "co.fs2"             %% "fs2-io"                 % fs2Version
libraryDependencies += "org.apache.commons"  % "commons-csv"            % "1.14.1" % Test
libraryDependencies += "org.scalameta"      %% "munit"                  % "1.3.7"  % Test

scalacOptions ++= Seq(
  "-encoding",
  "utf8",
  "-deprecation",
  "-feature",
  "-unchecked",
  "-language:experimental.macros",
  "-language:higherKinds",
  "-language:implicitConversions",
  "-Wunused:implicits",
  "-Wunused:explicits",
  "-Wunused:imports",
  "-Wunused:locals",
  "-Wunused:params",
  "-Wunused:privates",
  "-Werror"
)

// The file-reading tests pass resource paths to the CSV parser.
Test / exportJars := false
