# RequiemSleepSkip

[![Paper](https://img.shields.io/badge/Paper-1.21-2f6fb3?style=flat-square)](https://papermc.io/)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21-3fa34d?style=flat-square)
![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Version](https://img.shields.io/badge/version-1.0.0-blue?style=flat-square)

Голосование за пропуск ночи

[Скачать последний релиз](https://github.com/InkVortexOff/RequiemSleepSkip/releases/latest) · [Все релизы](https://github.com/InkVortexOff/RequiemSleepSkip/releases) · [Сообщить о проблеме](https://github.com/InkVortexOff/RequiemSleepSkip/issues)

## Возможности

- **Голосование за пропуск ночи**
- Команда `/sleep` — Голос за пропуск ночи
- Команда `/rss` — Перезагрузка конфига
- Гибкая конфигурация (`config.yml`): разделы `mode`, `percent`, `amount`, `skip-seconds`, `message-vote`, `message-start`, `message-done`, `message-actionbar`.

## Команды

| Команда | Описание |
| --- | --- |
| `/sleep` | Голос за пропуск ночи · `/sleep` |
| `/rss` | Перезагрузка конфига · `/rss` |

## Права

| Право | Назначение |
| --- | --- |
| `requiem.sleepskip.reload` | Перезагрузка конфига |

## Установка

1. Скачайте `RequiemSleepSkip-1.0.0.jar` со страницы релизов.
2. Положите jar в папку `plugins/` сервера Paper.
3. Запустите сервер — конфигурация появится в `plugins/RequiemSleepSkip/config.yml`.

## Сборка из исходников

```bash
mvn clean package
```

## Автор

Разработано студией **InkVortexOff**.

## Лицензия

MIT — см. файл [LICENSE](LICENSE).
