name         := "itto-csv"
version      := "2.1.3"
organization := "com.github.gekomad"
scalaVersion := "2.13.18"
val fs2Version = "3.16.0"
scalacOptions ++= {
  if (scalaVersion.value.startsWith("2.12")) {
    Seq("-Ypartial-unification")
  } else {
    Seq.empty
  }
}
scalacOptions ++= Seq(
  "-deprecation",
  "-encoding",
  "UTF-8",
  "-language:postfixOps",
  "-feature",
  "-unchecked",                    // Enable additional warnings where generated code depends on assumptions.
  "-Xcheckinit",                   // Wrap field accessors to throw an exception on uninitialized access.
  "-Xlint:private-shadow",         // A private field (or class parameter) shadows a superclass field.
  "-Xlint:stars-align",            // Pattern sequence wildcard must align with sequence component.
  "-Xlint:type-parameter-shadow",  // A local type parameter shadows a type already in scope.
  "-Ywarn-dead-code",              // Warn when dead code is identified.
  "-Ywarn-extra-implicit",         // Warn when more than one implicit parameter section is defined.
  "-Xlint:missing-interpolator",   // A string literal appears to be missing an interpolator id.
  "-Xlint:nullary-unit",           // Warn when nullary methods return Unit.
  "-Xlint:option-implicit",        // Option.apply used implicit view.
  "-Xlint:package-object-classes", // Class or object defined in package object.
  "-explaintypes",                 // Explain type errors in more detail.
  "-Xfatal-warnings"
)

libraryDependencies += "co.fs2"             %% "fs2-core"               % fs2Version
libraryDependencies += "co.fs2"             %% "fs2-io"                 % fs2Version
libraryDependencies += "com.chuusai"        %% "shapeless"              % "2.3.13"
libraryDependencies += "com.github.gekomad" %% "scala-regex-collection" % "2.0.2"
libraryDependencies += "com.storm-enroute"  %% "scalameter"             % "0.21"   % Test
libraryDependencies += "org.scalameta"      %% "munit"                  % "1.3.7"  % Test
libraryDependencies += "org.apache.commons"  % "commons-csv"            % "1.14.1" % Test
libraryDependencies += "org.scalacheck"     %% "scalacheck"             % "1.20.0" % Test

Test / testOptions += Tests.Argument(TestFrameworks.ScalaCheck, "-minSuccessfulTests", "1000")

// The file-reading tests pass resource paths to the CSV parser.
Test / exportJars := false
