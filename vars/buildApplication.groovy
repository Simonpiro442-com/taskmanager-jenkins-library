def call() {
    echo "Starting application build"

    sh './gradlew clean assemble'

    echo "Application build completed"
}