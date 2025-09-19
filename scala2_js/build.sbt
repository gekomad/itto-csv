import org.scalajs.linker.interface.{ESVersion, ModuleSplitStyle}

enablePlugins(ScalaJSPlugin)

name                            := "itto-csv"
version                         := "2.1.3"
scalaVersion                    := "2.13.18"
organization                    := "com.github.gekomad"
scalaJSUseMainModuleInitializer := false
scalaJSLinkerConfig ~= (_.withESFeatures(_.withESVersion(ESVersion.ES2018)))
scalaJSLinkerConfig ~= {
  _.withModuleKind(ModuleKind.ESModule)
    .withModuleSplitStyle(ModuleSplitStyle.SmallModulesFor(List("scala2Js")))
}

scalacOptions ++= {
  if (scalaVersion.value.startsWith("2.12")) {
    Seq("-Ypartial-unification", "-Xfatal-warnings")
  } else {
    Seq("-Xfatal-warnings")
  }
}

libraryDependencies += "co.fs2"             %% "fs2-core"               % "3.16.0"
libraryDependencies += "co.fs2"             %% "fs2-io"                 % "3.16.0"
libraryDependencies += "com.chuusai"        %% "shapeless"              % "2.3.13"
libraryDependencies += "com.github.gekomad" %% "scala-regex-collection" % "2.0.2"
libraryDependencies += "org.scala-js"       %% "scalajs-dom"            % "2.8.1"
libraryDependencies += "org.scalameta"      %% "munit"                  % "1.3.7"  % Test
libraryDependencies += "org.scalacheck"     %% "scalacheck"             % "1.20.0" % Test
