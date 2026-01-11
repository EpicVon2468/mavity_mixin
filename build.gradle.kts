@file:OptIn(ExperimentalKotlinGradlePluginApi::class)
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi

plugins {
	kotlin("jvm") version "2.3.0"
	id("application")
}

// Main-Class: com.example.test_target.Main
application {
	applicationName = "MavityMixin"
	mainClass = "com.example.test_target.Main"
	// sudo ln -s ~/IdeaProjects/mavity_mixin/build/libs/mavity_mixin-dev.jar /usr/java/packages/lib/mavity_mixin-dev.jar
	applicationDefaultJvmArgs = mutableListOf("-javaagent:/usr/java/packages/lib/mavity_mixin-dev.jar")
}

// The jar needs to be present so the symlink in `/usr/java/packages/lib` will work.
tasks.run.get().dependsOn("build")

group = "io.github.epicvon2468.mavity_mixin"
version = "dev"

kotlin {
	jvmToolchain(25)
	kotlinDaemonJvmArgs = listOf("-XX:+UseCompactObjectHeaders", "--enable-native-access=ALL-UNNAMED")
}

// TODO: You can load user agents at runtime.  Use that instead.
// Why this isn't default behaviour, I don't know.  But this works, so yay?
tasks.jar.get().apply {
	manifest {
		this.from(project.file("src/main/resources/META-INF/MANIFEST.MF"))
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.ow2.asm:asm:9.9.1")
	implementation("org.ow2.asm:asm-analysis:9.9.1")
	implementation("org.ow2.asm:asm-commons:9.9.1")
	implementation("org.ow2.asm:asm-tree:9.9.1")
	implementation("org.ow2.asm:asm-util:9.9.1")
	// TODO: Swap out for ObjectWeb ASM (?)
	implementation("org.javassist:javassist:3.30.2-GA")
}