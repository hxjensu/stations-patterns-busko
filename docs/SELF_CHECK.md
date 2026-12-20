# Результаты самопроверки лабораторной работы № 11

| Параметр | Результат |
|---|---|
| Исполнитель | Бусько А.С., СИ-41 |
| Вариант | 4 |
| Источник | vgkozlov/stations-patterns, main 768bcb1acf395db325fb4b5870b4bcd7668539fc |
| Восстановление исходного проекта | 20 файлов, Git blob SHA проверены |
| Исходные тесты | 11/11, 0 ошибок |
| После рефакторинга | 11/11, 0 ошибок |
| После добавления BORDER | 12/12, 0 ошибок |
| Первоначальные тестовые файлы | Все четыре побайтово не изменены |
| Main | Запущен на трёх этапах, исходный и итоговый вывод совпадают |
| Диаграммы | Factory и Observer, Mermaid и изображения |
| Отчёт | Четыре паттерна, фрагменты, признаки, назначение, ответы, вывод |
| Перенос файлов | Готовые файлы вместо патчей; промежуточная версия StationDescriber отдельно |
| Maven | `mvn --batch-mode --no-transfer-progress test`: 12/12, 0 ошибок |
| GitHub | PR #1 в hxjensu/stations-patterns-busko открыт в main; проверяющие не назначены; GitHub Actions Maven tests — success |

Тестирование: Eclipse ECJ 3.39.0 с целевым уровнем Java 17, JUnit Platform Console 1.10.2 с JUnit Jupiter 5.10.2, Java runtime 21. Подлинные логи в test-results.

GitHub Actions Maven tests для PR #1 завершился успешно.

Локально успешно выполнены Maven тесты, включая BorderStationTest, и запущен Main. GitHub Actions Maven tests завершился успешно.
