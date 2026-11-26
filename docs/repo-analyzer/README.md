# Repo Analyzer

Утилита рекурсивно обходит указанный каталог, находит файлы с расширениями `.kt`, `.kts` и `.md`, подсчитывает для них количество строк и выводит статистику по расширениям, а также топ 3 самых длинных файлов.

## Ссылки на коммиты и CI

- [Монолит](https://github.com/rxwle/kfd--lazarev-/commit/1b4d28ea7fdc3fadbffcbae3a383ffe09a4b2e62)
- [Модули](https://github.com/rxwle/kfd--lazarev-/commit/9542d2c2827d65aa4ca6a817f0a137ce5c7ac183)
- [Успешный прогон CI для ветки hw/repo-analyzer](https://github.com/rxwle/kfd--lazarev-/actions/runs/45827640200)

## Запуск

Сборка и запуск осуществляются через Gradle Wrapper из корня проекта:

```bash
./gradlew :cli:run --args=".." --console=plain
```

## Эксперимент со сборкой

Правка: заменил `group.sumOf { it.lines }` на `group.map { it.lines }.sum()` в `:core`. Публичные сигнатуры и вывод программы не изменились.

**Прогноз до правки:** `:core:compileKotlin` выполнится, `:cli:compileKotlin` — `UP-TO-DATE` (из-за compile avoidance).

**Статусы после правки:**
- `:core:compileKotlin` — выполнилась (задача выполнилась заново).
- `:cli:compileKotlin` — `UP-TO-DATE` (задача пропущена).

**Объяснение:** Изменилась только внутренняя реализация модуля `:core`. Его публичные сигнатуры остались прежними, а исходники `:cli` не менялись. Gradle использует механизм compile avoidance, поэтому он понял, что пересобирать `:cli` не нужно. Прогноз совпал с логом.