# DS3 Max Damage Calculator

Aplicacion de escritorio que estima el arma y el buff con mayor daño
combinando niveles, requisitos de armas y multiplicadores sencillos.

> Esta es una calculadora simplificada. La formula no reproduce completamente
> las curvas de scaling, infusions, AR, resistencias ni bonos de juego de
> Dark Souls III.

## Requisitos

- Java 17 o posterior
- Maven 3.9 o posterior

## Interfaz grafica

```bash
mvn clean package
java -jar target/ds3-max-damage-calculator-1.0.0.jar
```

La ventana permite introducir los cuatro atributos y calcular la mejor
combinacion disponible. Requiere un entorno de escritorio con soporte grafico.

## Modo consola

```bash
java -jar target/ds3-max-damage-calculator-1.0.0.jar --cli
```

## Probar

```bash
mvn test
```
