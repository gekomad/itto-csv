lazy val scala2 = project.in(file("scala2"))
lazy val scala2Js = project.in(file("scala2_js"))
lazy val scala3 = project.in(file("scala3"))
lazy val scala3Js = project.in(file("scala3_js"))

ThisBuild / version := (scala2 / version).value

lazy val root = project
  .in(file("."))
  .aggregate(scala2, scala2Js, scala3, scala3Js)
  .settings(
    name := "itto-csv-root",
    crossScalaVersions := Nil,
    publish / skip := true
  )
