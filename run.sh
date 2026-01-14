#!/bin/bash

# Get JavaFX dependencies from Maven repository
JAVAFX_HOME="/Users/macbook/.m2/repository/org/openjfx"

# Build module path
MODULE_PATH="$JAVAFX_HOME/javafx-base/21.0.1/javafx-base-21.0.1.jar:$JAVAFX_HOME/javafx-base/21.0.1/javafx-base-21.0.1-mac-aarch64.jar:$JAVAFX_HOME/javafx-graphics/21.0.1/javafx-graphics-21.0.1.jar:$JAVAFX_HOME/javafx-graphics/21.0.1/javafx-graphics-21.0.1-mac-aarch64.jar:$JAVAFX_HOME/javafx-controls/21.0.1/javafx-controls-21.0.1.jar:$JAVAFX_HOME/javafx-controls/21.0.1/javafx-controls-21.0.1-mac-aarch64.jar:$JAVAFX_HOME/javafx-fxml/21.0.1/javafx-fxml-21.0.1.jar:$JAVAFX_HOME/javafx-fxml/21.0.1/javafx-fxml-21.0.1-mac-aarch64.jar"

# Classpath with compiled classes and other dependencies
CLASSPATH="target/classes:/Users/macbook/.m2/repository/org/postgresql/postgresql/42.7.7/postgresql-42.7.7.jar:/Users/macbook/.m2/repository/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar"

# Run the application with necessary VM arguments for macOS
java --module-path "$MODULE_PATH" \
     --add-modules javafx.controls,javafx.fxml \
     --add-opens java.base/java.lang.reflect=ALL-UNNAMED \
     --add-opens java.base/java.lang=ALL-UNNAMED \
     --add-opens java.base/java.util=ALL-UNNAMED \
     -Djava.awt.headless=false \
     -XstartOnFirstThread \
     -cp "$CLASSPATH" \
     org.adriano.Main
