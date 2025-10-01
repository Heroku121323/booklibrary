#!/bin/bash

# Скрипт для запуска Book Manager приложения

echo "🚀 Запуск Book Manager..."
echo ""

# Проверка Java
if ! command -v java &> /dev/null; then
    echo "❌ Java не найдена. Установите Java 17 или выше."
    exit 1
fi

echo "✅ Java version:"
java -version
echo ""

# Запуск через скомпилированный JAR
if [ -f "target/bookmanager-1.0.0.jar" ]; then
    echo "📦 Запуск из JAR файла..."
    java -jar target/bookmanager-1.0.0.jar
else
    echo "❌ JAR файл не найден. Сначала соберите проект."
    echo "   Откройте проект в IDE и запустите BookManagerApplication.java"
    exit 1
fi

