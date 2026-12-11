import org.gradle.plugin.compatibility.compatibility

plugins {
    `kotlin-dsl`
    id("com.gradle.plugin-publish") version "2.2.1"
}

group = "education.cccp"
version = "0.0.1"

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation("com.google.api-client:google-api-client:2.7.2")
    implementation("com.google.apis:google-api-services-sheets:v4-rev20250211-2.0.0")
    implementation("com.google.auth:google-auth-library-oauth2-http:1.33.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.12.2")
    testImplementation("org.testcontainers:testcontainers:1.20.6")
    testImplementation("org.testcontainers:junit-jupiter:1.20.6")
}

gradlePlugin {
    website = "https://github.com/cccp-education/notebook-gradle"
    vcsUrl = "https://github.com/cccp-education/notebook-gradle.git"

    plugins {
        create("notebookPlugin") {
            id = "education.cccp.notebook"
            displayName = "Notebook Gradle Plugin"
            description = "Observability pipeline for Google Colab notebooks. " +
                "Automated logging Colab -> Sheets -> GAS -> GitHub -> CI/CD " +
                "with AI correction and a modelable CSV history."
            tags = listOf("colab", "notebook", "observability", "gspread",
                "google-sheets", "google-apps-script", "ci-cd", "fine-tuning")
            implementationClass = "com.cheroliv.notebook.NotebookLoggingPlugin"
            compatibility {
                features {
                    configurationCache.set(false)
                    isolatedProjects.set(false)
                }
            }
        }
    }
}

tasks.test {
    useJUnitPlatform()
}
