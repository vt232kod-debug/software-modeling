# Таблиця простежуваності (модель, код, тест)

Усі шляхи відносно `src/main/java/ua/ztu/mapz/` і `src/test/java/ua/ztu/mapz/`. Тести ТК-nn (у таблиці TCnn) відповідають `models/Лаб10_тест_кейси.csv`.

| № | Елемент моделі | Елемент коду | Тест |
|---|---|---|---|
| 1 | ЛР2, клас ЗбереженеСлово | `learning/SavedWord` | DictionaryScenarioTest TC20-TC25; ReviewCardTest, ідентифікатор слова детермінований |
| 2 | ЛР2, клас СтанПовторення | `learning/ReviewCard` | ReviewCardTest TC01-TC19 |
| 3 | ЛР2, клас ВідомеСлово | `learning/KnownWord` | ReviewCardTest TC08, TC10; DictionaryScenarioTest TC24 |
| 4 | ЛР7, Словник у специфікації Z | `learning/Dictionary` | DictionaryScenarioTest TC20, TC21 |
| 5 | ЛР5, T0 початковий -> Нова | `ReviewCard(UUID, Clock)` | TC01, TC02 |
| 6 | ЛР5, T1 Нова -> Чекає (again, hard) | `ReviewCard.applyAnswer(Grade)` | TC01 |
| 7 | ЛР5, T2 Нова -> Повторення (good, easy) | `ReviewCard.applyAnswer(Grade)` | TC02 |
| 8 | ЛР5, T3 Чекає -> Настав | `ReviewCard.timeElapsed()` | TC03, TC11, TC13 |
| 9 | ЛР5, T4 Настав -> Чекає | `ReviewCard.applyAnswer(Grade)` | TC04, прихований шлях «Настав, again» |
| 10 | ЛР5, T5 Чекає -> Чекає | `ReviewCard.applyAnswer(Grade)` | TC04 |
| 11 | ЛР5, T6 Вчиться -> Повторення | `ReviewCard.applyAnswer(Grade)` | TC03, TC04, «Чекає, good» |
| 12 | ЛР5, T7 Повторення -> Повторення | `ReviewCard.applyAnswer(Grade)` | TC05 |
| 13 | ЛР5, T8 і T9 (забування, Перевчається) | `ReviewCard.applyAnswer(Grade)` | TC06, TC07 |
| 14 | ЛР5, T10 Перевчається -> Повторення | `ReviewCard.applyAnswer(Grade)` | TC06, TC07 |
| 15 | ЛР5, T11 внутрішній перехід позначитиВідомим | `ReviewCard.markKnown()`, `SavedWord.markKnown()` | TC08, TC10, прихований шлях «Нова, знаю» |
| 16 | ЛР5, T12 видалити() | `ReviewCard.remove()`, `SavedWord.remove()` | TC09, TC10 |
| 17 | ЛР5, охорона прострочене() | `ReviewCard.isOverdue()` | TC11, TC12, TC13 |
| 18 | ЛР5, подія без переходу | `learning/TransitionRejectedException` | TC14-TC19 і приховані шляхи |
| 19 | ЛР7, інваріанти повторень і стану (Z) | `ReviewCard.checkInvariants()`, І1-І5 | InvariantsTest, інваріант 1 |
| 20 | ЛР7, dom позначене входить у збережені | `Dictionary.checkInvariants()` | InvariantsTest, інваріант 2 |
| 21 | ЛР7, передумова ДодатиСлово, менше 100 слів | `Dictionary.addWord`, `MAX_WORDS`, `WordLimitReachedException` | InvariantsTest, інваріант 3; TC20, TC21 |
| 22 | ЛР10, сценарії S1-S6 процесу BPMN | `Dictionary`, `SavedWord`, `ReviewCard` | DictionaryScenarioTest TC20-TC25 |
| 23 | ЛР5, T13 і T14, історія H (проєктне розширення продукту) | `ReviewCard.postpone()`, `resume()`, `ReviewState.POSTPONED` | `historyRestoresWaiting`, `historyRestoresDue`, `StateEventMatrixTest` |
| 24 | ЛР9, контейнер «Сервер вебзастосунку» | `app/HealthServer`, `app/Main`, `Dockerfile` | HealthServerTest; локальний запуск compose |
| 25 | ЛР9, контейнер «Сховище даних» PostgreSQL 17 і pgvector | сервіс `db` у `docker-compose.yml` | перевірка pg_isready, локальний запуск compose |
