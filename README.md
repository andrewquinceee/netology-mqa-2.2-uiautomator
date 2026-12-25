# ДЗ №9. UI Automator и GitHub Actions

Артемьев Андрей

За основу взят [лекционный проект Нетологии](https://gitverse.ru/netology/mqa-homeworks/content/mqa-video/2.2%20UI%20Automator/sample).

## Проверки

В [ChangeTextTest.kt](app/src/androidTest/kotlin/ru/netology/testing/uiautomator/ChangeTextTest.kt) три теста приложения. Перед каждым тестом заново открывается MainActivity.

| Тест | Ожидаемый результат |
| --- | --- |
| testChangeText | После нажатия кнопки изменения текста отображается Netology. |
| testBlankInputKeepsText | Пустая строка и строка из трёх пробелов сохраняют исходную надпись. После каждого нажатия выполняется отдельное сравнение. |
| testOpenTextInNewActivity | В ShowTextActivity отображается введённая строка Android UI Automator. |

На втором экране тест до пяти секунд ждёт появления элемента с ID text. Этот ID определён по [разметке второй Activity](app/src/main/res/layout/activity_show_text.xml).

## Запуск

Для локальной проверки нужны JDK 17, Android SDK 34 и запущенный эмулятор или подключённое устройство.

```bash
chmod +x gradlew
./gradlew build
./gradlew connectedCheck
```

[Android CI](.github/workflows/android.yml) запускается при push, pull request и вручную через Actions. После сборки приложение проверяется на эмуляторе Android 10 (API 29) под Ubuntu с KVM. Отчёты доступны в разделе Artifacts завершённого запуска, если Gradle успел их сформировать.
