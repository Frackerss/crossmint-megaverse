plugins {
    id("java")
    id("application")
    id("io.freefair.lombok") version "8.6"
}

group = "org.crossmint.megaverse"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

// The mainClassName is not needed anymore as we have specific tasks
// application {
//     mainClass.set("com.crossmint.megaverse.Main")
// }

dependencies {
    compileOnly("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("runPhase1") {
    group = "Execution"
    description = "Runs the Phase1 execution"
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.crossmint.megaverse.app.Phase1")
}

tasks.register<JavaExec>("runResetPhase1") {
    group = "Execution"
    description = "Runs the Reset of the Phase1 execution"
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.crossmint.megaverse.app.ResetPhase1")
}
