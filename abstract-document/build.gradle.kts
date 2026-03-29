plugins {
    kotlin("jvm")
    application
}

dependencies {
    implementation(platform(project(":platform")))
    implementation("org.slf4j:slf4j-api")
    runtimeOnly("ch.qos.logback:logback-classic")

    testImplementation(kotlin("test"))
}

application {
    mainClass.set("dev.stevennguyen.abstractdocument.AppKt")
}

tasks.test {
    useJUnitPlatform()
}