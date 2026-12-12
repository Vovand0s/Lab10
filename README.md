[README.md](https://github.com/user-attachments/files/36267947/README.md)
# University Information System

Лабораторная работа по UML-моделированию университетской информационной системы. Проект выполнен в Visual Paradigm 18.1. 
## Файлы проекта

| Файл | Содержание |
| --- | --- |
| [University-English.vpp](src/visualParadigm/University-English.vpp) | Основной проект Visual Paradigm с четырьмя UML-диаграммами |
| [University-English-Reverse.vpp](University-English-Reverse.vpp) | Диаграмма классов, восстановленная из Java через Instant Reverse |
| [University-English-Java.zip](University-English-Java.zip) | Java-исходники, результат контрольного запуска и соответствие прецедентов требованиям |

## Диаграммы

- **Class Diagram** — восемь классов, описывающих структуру университета, сотрудников, проекты и курсы.
- **Use Cases** — пять прецедентов в границе системы University Information System.
- **Activity** — действия в сценарии назначения сотрудника на проект, от выбора сотрудника до подтверждения или отказа.
- **Sequence** — вызовы методов классов University и ResearchEmployee для того же сценария. Фрагмент alt содержит ветви подтверждения и отказа.

Чтобы просмотреть или изменить диаграммы, скачайте файлы VPP и откройте их в Visual Paradigm.

## Запуск Java

Установите JDK 11 или новее. Распакуйте архив с исходниками, откройте PowerShell в распакованной папке и выполните:

```powershell
$files = (Get-ChildItem ./src/*.java).FullName
javac -encoding UTF-8 -d classes $files
java -cp classes University
```

Ожидаемый вывод:

```text
University model started.
Employee count: 0
```

Запуск проверяет компиляцию и выполнение каркаса. При старте создаётся пустой объект University, поэтому число сотрудников равно нулю. Бизнес-операции оставлены заглушками.
