# Guía 6 · Balanceo de paréntesis y expresiones postfijas

Calculadora de expresiones aritméticas hecha con una pila propia. Recibe una expresión en notación infija, comprueba que esté bien formada y balanceada, la convierte a notación postfija y la evalúa. Ejercicio del curso Estructura de Datos, tercer semestre de Ingeniería de Software, Universidad Manuela Beltrán (2025).

## Cómo funciona

1. **Normaliza la expresión** (`common/normalizar.java`): quita los espacios, reemplaza cada número por una letra y guarda su valor en un mapa, y escribe las multiplicaciones implícitas (por ejemplo, entre un número y un paréntesis que abre).
2. **Valida la sintaxis** (`expresiones/InfijaAPostfija.java`): rechaza operadores consecutivos, paréntesis vacíos, operadores pegados a un paréntesis donde no corresponde y expresiones que terminan en operador.
3. **Convierte de infija a postfija** con una pila de operadores y dos tablas de prioridad: una para el operador que llega y otra para el que está en la cima de la pila. Si queda un paréntesis sin abrir o sin cerrar, informa «Expresión no balanceada».
4. **Evalúa la expresión postfija** (`operarexpresionespostfija/Operar.java`) con una pila de valores.

Admite los operadores `+`, `-`, `*`, `/` y `^`, y los agrupadores `()`, `[]` y `{}`.

Al terminar muestra la expresión original, la normalizada, el valor asignado a cada letra, la expresión postfija y el resultado. Durante la conversión imprime en la consola el estado de la pila en cada paso.

### Ejemplo

| | |
|---|---|
| Entrada | `{2*[3+4-(8/2^2)-1]-5}` |
| Normalizada | `{a*[b+c-(d/e^f)-g]-h}` |
| Postfija | `abc+def^/-g-*h-` |
| Resultado | `3.0` |

## Estructura

| Paquete | Contenido |
|---|---|
| `pila` | `Pila<T>`, enlazada y genérica (`push`, `pop`, `peek`, `isEmpty`, `size` y constructor de copia), y su `Nodo<T>`. |
| `common` | `normalizar`: preparación de la expresión. |
| `expresiones` | `InfijaAPostfija`: validación y conversión. |
| `operarexpresionespostfija` | `Operar`: evaluación de la expresión postfija. |
| `BackEnd` | `BalanceoParentesis`: punto de entrada; pide la expresión y muestra el resultado con cuadros de diálogo. |

## Diagramas

![Diagrama de clases](diagramaClases.png)

![Diagrama de casos de uso](diagramaCasosDeUso.png)

El repositorio incluye también los dos procesos modelados en BPMN: `infijaAPostfija.bpmn` y `operarPostFija.bpmn`.

## Cómo ejecutarlo

Requiere JDK 23 o posterior y Maven.

```bash
mvn compile exec:java -Dexec.mainClass=BackEnd.BalanceoParentesis
```
