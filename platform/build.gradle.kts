plugins {
    `java-platform`
}

group = "dev.stevennguyen"
version = "0.0.1-SNAPSHOT"

javaPlatform {
    allowDependencies()
}

dependencies {
    constraints {
        api("org.springframework.boot:spring-boot-starter:3.4.4")
        api("org.springframework.boot:spring-boot-starter-web:3.4.4")
        api("org.springframework.boot:spring-boot-starter-actuator:3.4.4")
        api("org.junit.jupiter:junit-jupiter-engine:5.11.4")
        api("org.junit.jupiter:junit-jupiter-params:5.11.4")
        api("org.mockito:mockito-core:5.14.2")
        api("org.slf4j:slf4j-api:2.0.17")
        api("ch.qos.logback:logback-classic:1.5.18")
        api("com.google.code.gson:gson:2.11.0")
        api("com.google.inject:guice:6.0.0")
        api("org.mongodb:bson:5.4.0")
        api("org.mongodb:mongodb-driver-legacy:5.4.0")
        api("com.h2database:h2:2.3.232")
    }
}