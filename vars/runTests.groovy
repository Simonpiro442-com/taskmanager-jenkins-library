def call() {
    echo "Starting application tests"

    sh './ gradlew test'

    echo "Application tests completed"
}