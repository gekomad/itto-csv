ThisBuild / organization         := "com.github.gekomad"
ThisBuild / organizationName     := "com.github.gekomad"
ThisBuild / organizationHomepage := Some(uri("https://github.com/gekomad"))

ThisBuild / scmInfo := Some(
  ScmInfo(
    uri("https://github.com/gekomad/itto-csv"),
    "scm:git:https://github.com/gekomad/itto-csv.git"
  )
)

ThisBuild / developers := List(
  Developer(
    id = "gekomad",
    name = "Giuseppe Cannella",
    email = "giuseppe.cannella@gmail.com",
    url = uri("https://github.com/gekomad")
  )
)

ThisBuild / description          := "A pure Scala library for working with CSV"
ThisBuild / licenses             := List("Apache 2" -> uri("https://www.apache.org/licenses/LICENSE-2.0.txt"))
ThisBuild / homepage             := Some(uri("https://github.com/gekomad/itto-csv"))
ThisBuild / pomIncludeRepository := { _ => false }
ThisBuild / publishMavenStyle    := true

ThisBuild / credentials ++= {
  val centralCredentials = Path.userHome / ".sbt" / "sonatype_central_credentials"
  if (centralCredentials.isFile) Seq(Credentials(centralCredentials))
  else Nil
}

ThisBuild / publishTo := {
  val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value) Some("central-snapshots" at centralSnapshots)
  else localStaging.value
}
