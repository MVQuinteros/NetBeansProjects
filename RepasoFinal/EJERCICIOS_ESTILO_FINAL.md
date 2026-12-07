# EJERCICIOS ESTILO FINAL — Vectores, Matrices y ArrayList

> Ejercicios nuevos con el mismo estilo que los 6 modelos de final.
> Se resuelven sin clases de dominio: usando métodos, vectores, matrices y
> `ArrayList`, como en `RepasoParcial` y `RepasoFinal`.
> Usar `float` para promedios y validar todos los índices.
>
> Este archivo contiene **solo enunciados**: no incluye soluciones.

---

## Cobertura

| Ej. | Vectores | Matrices | ArrayList | Métodos principales |
|---|---|---|---|---|
| 1 | paralelos + burbuja | 5×3 | paralelos | `isEmpty`, `contains`, `indexOf`, `remove` |
| 2 | acumulador | N×4 | paralelos | `get`, `set`, `isEmpty`, for-each |
| 3 | acumulador | N×3 | paralelos | `add(0, ...)`, `indexOf`, `isEmpty` |
| 4 | ArrayList → vector + matriz | N×2 | paralelos | `remove(objeto)`, `isEmpty` |
| 5 | vector + columnas | N×3 | paralelos | orden manual con `get`/`set`, `indexOf` |
| 6 | ArrayList → vector + matriz | N×2 | dinámicos | `add(indice)`, `remove(indice)`, `isEmpty` |

---

## Ejercicio 1 — Librería “El Estudiante”

Una librería quiere analizar las ventas de sus **5 libros más vendidos** durante **3 meses**.

1. Cargar por teclado el título de cada libro y sus ventas mensuales en una matriz `int[5][3]`.
2. Calcular el total trimestral de cada libro en un vector `int[5]` paralelo y mostrar título + total.
3. Calcular e informar el promedio general de ventas de todos los libros.
4. Ordenar títulos y totales de mayor a menor con el método burbuja (vectores paralelos) y mostrar el ranking.
5. Pasar a dos `ArrayList` paralelos (`titulosDestacados`, `totalesDestacados`) solo los libros cuyo total supere el promedio general.
6. Validar con `isEmpty()`. Si hay elementos, mostrarlos con su posición e informar la cantidad.
7. Pedir un título y buscar en la lista de destacados con `contains()` e `indexOf()`.
8. Si la lista no está vacía, eliminar el último elemento de ambas listas con `remove(size()-1)` y mostrar la lista final.

**Estructuras:** matriz, vectores paralelos, `ArrayList` paralelos.

---

## Ejercicio 2 — Gimnasio “Fuerza”

Un gimnasio evalúa a **N socios** en **4 evaluaciones** (notas de 0 a 10).

1. Pedir N (> 0). Cargar nombre y 4 notas en una matriz `float[N][4]`.
2. Calcular el promedio individual en un `float[]` paralelo y mostrar nombre, notas y promedio.
3. Informar el socio con menor promedio y cuál fue ese promedio.
4. Pasar a dos `ArrayList` paralelos solo los socios con promedio >= 6.
5. Validar con `isEmpty()`. Si hay elementos, mostrarlos en orden inverso, del último al primero, sin modificar el orden de la lista.
6. Pedir una posición válida y un nuevo promedio; actualizar la lista de promedios con `set()` y volver a mostrar.
7. Recorrer la lista de promedios con `for-each` y contar cuántos socios tienen promedio >= 8.

**Estructuras:** matriz, vector, `ArrayList` paralelos.

---

## Ejercicio 3 — Empresa de transporte “Ruta Sur”

Una empresa tiene entre **3 y 6 choferes** y registra sus viajes de **3 meses**.

1. Pedir la cantidad de choferes (entre 3 y 6) y validar.
2. Cargar nombre y cantidad de viajes de cada mes en una matriz `int[cant][3]`.
3. Calcular el total acumulado de cada chofer en un `int[]` paralelo y mostrar nombre + total.
4. Informar el total general de viajes, el chofer con mayor total y su monto.
5. Pedir un mínimo de viajes y pasar a dos `ArrayList` paralelos solo los choferes que superen ese mínimo.
6. Validar con `isEmpty()`. Si hay elementos, mostrarlos con posición y cantidad.
7. Pedir nombre y total de un nuevo chofer e insertarlo al inicio (índice 0) de ambas listas con `add(0, ...)`; mostrar la lista actualizada.
8. Pedir un nombre y buscarlo con `indexOf()`; informar la posición o que no está.

**Estructuras:** matriz, vector, `ArrayList` paralelos.

---

## Ejercicio 4 — Cine “Lumière”

Un cine registra películas hasta que el usuario ingresa **"fin"**. Cada película tiene entradas vendidas en **2 funciones**: matinée y noche.

1. Cargar en `ArrayList` paralelos (`peliculas`, `entradasMatinee`, `entradasNoche`) hasta ingresar `"fin"` como nombre de película. Validar que haya al menos 1.
2. Pasar los nombres a un `String[]` y las entradas a una matriz `int[cant][2]`.
3. Calcular el total de entradas por película en un `int[]` paralelo y mostrar película + funciones + total.
4. Ordenar películas y totales de mayor a menor con burbuja (vectores paralelos) y mostrar el ranking.
5. Pasar a dos `ArrayList` nuevos solo las películas con total > 100 entradas.
6. Validar con `isEmpty()`. Si hay elementos, mostrarlos; pedir el nombre de una película y eliminarla de ambas listas con `remove(objeto)` (usar `indexOf()` para la lista de totales).
7. Mostrar la lista final y la cantidad de películas que quedaron.

**Estructuras:** `ArrayList` → vector + matriz, vectores paralelos, `ArrayList` paralelos.

---

## Ejercicio 5 — Hotel “Descanso”

Un hotel registra **N huéspedes** y sus consumos en **3 servicios**: desayuno, almuerzo y cena.

1. Pedir N (> 0). Cargar nombre y consumos en una matriz `float[N][3]`.
2. Calcular el promedio por huésped en un `float[]`; mostrar nombre, consumos y promedio.
3. Recorrer la matriz por columnas para calcular el total de cada servicio e informar el servicio con mayor consumo.
4. Pasar a dos `ArrayList` paralelos los huéspedes con promedio >= 50.
5. Si la lista no está vacía, ordenar ambos `ArrayList` de mayor a menor según el promedio usando solo `get()` y `set()` (burbuja, sin `Collections.sort`), y mostrar el ranking.
6. Pedir el nombre de un huésped destacado; buscarlo con `indexOf()`. Si existe, pedir un nuevo promedio y actualizarlo con `set()`; si no, mostrar un mensaje.
7. Mostrar la lista actualizada e informar cuántos huéspedes tienen promedio >= 80.

**Estructuras:** matriz, vector, `ArrayList` paralelos, ordenamiento manual.

---

## Ejercicio 6 — Concurso de cocina “Sabor”

Un concurso registra participantes hasta que se ingresa **"fin"**. Cada participante recibe **2 puntajes**, uno de cada jurado.

1. Cargar nombres, puntaje del jurado 1 y puntaje del jurado 2 en `ArrayList` paralelos hasta ingresar `"fin"`. Validar que haya al menos 1 participante.
2. Mostrar el listado completo.
3. Pedir una posición válida, un nombre y los 2 puntajes; insertar el registro en esa posición en las 3 listas con `add(indice, ...)`, manteniendo la sincronización.
4. Pasar los nombres a un `String[]` y los puntajes a una matriz `float[cant][2]`.
5. Calcular el promedio de cada participante en un `float[]`.
6. Mostrar cada participante con sus 2 puntajes y su promedio.
7. Buscar el puntaje más alto dentro de la matriz e informar el valor, el participante y el jurado (1 o 2).
8. Ordenar participantes y promedios de menor a mayor con burbuja (vectores paralelos) y mostrar el listado.
9. Pasar a dos `ArrayList` nuevos los participantes con promedio >= 6. Si hay elementos, mostrarlos, pedir una posición válida y eliminar ese registro de ambas listas con `remove(indice)`; mostrar la lista final.

**Estructuras:** `ArrayList` dinámicos, vector, matriz, vectores paralelos.

---

## Desafíos extra — métodos del PDF

1. **`addAll` y `clear`:** tomar la lista de destacados del ejercicio 1, crear una lista nueva con `addAll()`, mostrar las dos, vaciar la nueva con `clear()` e informar `isEmpty()`.
2. **`subList`:** en el ejercicio 2, mostrar los primeros 3 aprobados con `subList(0, Math.min(3, aprobados.size()))`. Recordar que el segundo índice no se incluye.
3. **`Collections.frequency`:** en el ejercicio 5, contar cuántos huéspedes tienen exactamente `50` de promedio.
4. **`sort` y `Collections.sort`:** ordenar una lista simple de nombres con `lista.sort(...)` y otra de números con `Collections.sort(...)`, en ambos sentidos.

---

## Checklist de autocorrección

- ¿Validaste `N > 0`, el rango 3–6 y que la carga con `"fin"` tenga al menos un elemento?
- ¿Usaste `.length` para arrays y `.size()` para listas?
- ¿Mantuviste sincronizadas las estructuras paralelas al ordenar, insertar y eliminar?
- ¿Validaste los índices antes de `get()`, `set()` o `remove()`?
- ¿Usaste `isEmpty()` antes de mostrar o recorrer una lista filtrada?
- ¿Usaste un auxiliar en cada intercambio del burbuja?
- ¿Recorriste la matriz por filas o por columnas según lo pedido?
- ¿Convertiste a `float` antes de dividir para no perder decimales?
- ¿Evitaste `Collections.sort()` cuando la consigna pide ordenar con `get()` y `set()`?
