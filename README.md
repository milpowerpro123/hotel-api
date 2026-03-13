## Переключение между базами данных

Приложение поддерживает два профиля:
- `h2` - встроенная H2 база (по умолчанию)
- `postgres` - PostgreSQL

Для переключения:
1. Измените в `application.properties`:
   `spring.profiles.active=postgres`
2. Или запустите с параметром:
   `mvn spring-boot:run -Dspring-boot.run.profiles=postgres`

Для PostgreSQL требуется создать БД `hoteldb`:
```sql
CREATE DATABASE hoteldb;
```
## Swagger

После запуска приложения документация доступна по адресу:
`http://localhost:8092/property-view/swagger-ui.html`

Там можно протестировать все эндпоинты прямо в браузере.
