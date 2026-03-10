# Conversor de Moneda - Challenge ONE Java Back End

Proyecto en Java para convertir divisas consumiendo una API externa de tipo de cambio.

## Qué incluye

- Menú por consola
- Conversión entre varias monedas
- Consumo de API con `HttpClient`
- Deserialización JSON con `Gson`
- Manejo de errores básico
- Estructura lista para subir a GitHub

## Requisitos

- Java 17+
- Maven 3.9+
- API key de ExchangeRate-API

## Configuración

Crea un archivo `.env` en la raíz del proyecto:

```env
EXCHANGE_API_KEY=tu_api_key_aqui
```

También puedes usar una variable de entorno del mismo nombre.

## Ejecutar

```bash
mvn clean compile
mvn exec:java
```

## Estructura

```text
src/main/java/com/daniela/conversor
├── Main.java
├── model
│   └── CurrencyConversionResponse.java
├── service
│   └── ExchangeRateService.java
└── util
    └── EnvLoader.java
```

## Subir a GitHub

```bash
git init
git branch -M main
git add .
git commit -m "feat: conversor de moneda challenge one"
git remote add origin TU_URL_DEL_REPO
git push -u origin main
```
