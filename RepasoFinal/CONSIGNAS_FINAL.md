# CONSIGNAS — REPASO FINAL (Vectores, Matrices y ArrayList)

Ejercicios para el final, resueltos en el proyecto `RepasoFinal`.
Cada número coincide con la opción del menú.
Las marcadas con ★ son las más típicas de examen.

---

## PARTE A — VECTORES (1 a 6)

1. **★** Cargar N números enteros y mostrar: a) el vector, b) el promedio,
   c) cuántos elementos son mayores al promedio.
2. **★** Cargar N números e invertirlos (el primero pasa al último).
   Pista: recorrer hasta la mitad e intercambiar `v[x]` con `v[cant-1-x]`.
3. Ordenar con método burbuja de **menor a mayor** y después de **mayor a menor**.
4. **★** Cargar nombres y notas de N alumnos (vectores paralelos). Mostrar:
   promedio de notas, alumno con la nota más alta y nota más baja.
5. Cargar N números, buscar uno y mostrar su **primera posición** (o `-1`)
   y **cuántas veces aparece**.
6. Cargar N números y armar un **nuevo vector sin repetidos**, indicando cuántos quedaron.

---

## PARTE B — MATRICES (7 a 12)

7. **★** Cargar una matriz N×M y mostrar la **suma** y el **promedio** de todos sus elementos.
8. **★** Cargar una matriz N×M y mostrar la **suma de cada fila** y de **cada columna**.
9. **★** Cargar una matriz cuadrada N×N y mostrar solo la **diagonal principal**
   y la **diagonal secundaria**.
10. **★** Cargar una matriz N×M y mostrar su **transpuesta** (las filas pasan a columnas).
11. Cargar una matriz N×M y mostrar el **mayor** y el **menor**, con su fila y columna.
12. Cargar una matriz N×M y mostrar solo el **borde**: primera fila, última fila,
    primera columna y última columna.

---

## PARTE C — ARRAYLIST: EJERCICIOS DEL PDF (13 a 29)

> Estos ejercicios siguen el PDF "Ejercicios con listas (ArrayList)".
> Los tamaños fijos del PDF (5, 10, 6, 8, 20) se dejaron como cantidad
> configurable para poder probar con pocos datos.

13. Crear un `ArrayList<String>` de nombres, agregar N, mostrarlos y mostrar la
    cantidad total. Métodos: `add()`, `size()`, `get()`.
14. Crear una lista de números enteros, solicitar un índice y mostrar el elemento
    que ocupa esa posición, validando que exista. Métodos: `get()`, `size()`, `isEmpty()`.
15. Crear una lista de ciudades, solicitar una posición y un nuevo nombre, y
    reemplazar el elemento correspondiente. Métodos: `set()`, `get()`.
16. Cargar números y solicitar una posición para eliminar. Mostrar la lista antes
    y después. Métodos: `remove(indice)`, `size()`. Extra: `remove(objeto)`.
17. Crear una lista inicialmente vacía, agregar elementos y comprobar si está vacía
    antes y después de la carga. Métodos: `isEmpty()`, `add()`.
18. Cargar nombres e insertar uno nuevo en una posición indicada. Los elementos
    posteriores se desplazan automáticamente. Métodos: `add(indice, elemento)`.
19. Cargar números y mostrarlos desde el último hasta el primero, sin modificar el
    orden de la lista. Métodos: `for`, `get()`, `size()`.
20. Cargar nombres y solicitar uno para determinar si está presente.
    Métodos: `contains()`, `indexOf()`.
21. Cargar números con posibles repetidos, solicitar un valor e informar todas las
    posiciones donde aparece. Métodos: `for`, `get()`.
22. Cargar enteros y contar cuántos son pares y cuántos impares.
    Métodos: `for-each`, `size()`.
23. Cargar temperaturas y contar cuántas superan un límite ingresado.
    Métodos: `for-each`.
24. Cargar enteros e informar el mayor y el menor **sin** usar métodos automáticos.
    Métodos: `get()`, `size()`.
25. Cargar notas, calcular el promedio y mostrar cuántas están por encima de él.
    Métodos: `for`, `size()`.
26. Solicitar un número y determinar cuántas veces aparece en la lista.
    Métodos: `Collections.frequency()` o recorrido manual.
27. Ordenar listas con `lista.sort(...)` y `Collections.sort(...)`, de menor a mayor
    y de mayor a menor.
28. Combinar dos listas con `addAll()` y vaciar una lista con `clear()`.
29. Trabajar con un rango usando `subList(desde, hasta)` (recordar que `hasta` no se incluye).

### Extras (no están en el PDF)

30. Cargar enteros y eliminar todos los pares con `removeIf()`.
31. Representar una matriz 3×3 como `ArrayList<ArrayList<Integer>>`, mostrarla
    y sumar todos sus elementos.

---

## PARTE D — CONVERSIONES: “PASEAR” ENTRE ESTRUCTURAS (32 a 40)

> Esta es la parte central del final: el mismo dato viajando de una estructura a otra.

32. **★** `int[]` → `ArrayList<Integer>` → `int[]`.
33. **★** `ArrayList<Integer>` → `int[]`.
34. **★** `int[]` → `int[][]` (reshape F×C, validando que `F*C == vector.length`).
35. **★** `int[][]` → `int[]` (aplanar fila por fila).
36. `int[][]` → `ArrayList<Integer>`.
37. **★** `ArrayList<Integer>` → `int[][]`.
38. **★** `int[][]` → `ArrayList<ArrayList<Integer>>` → `int[][]`.
39. **★** Extraer una **fila** y una **columna** de una matriz a vectores,
    y armar una matriz nueva a partir de dos vectores-fila.
40. **★** (extra) Repetir el "paseo" completo usando los métodos
    reutilizables de `Conversor` (ver `CHULETA_ESTRUCTURAS.md`, sección 5).

---

## PARTE E — INTEGRADORES TIPO EXAMEN (41 a 43)

41. **★** Cargar las notas de N alumnos en M materias guardando cada alumno
    en un `ArrayList<Float>`; pasarlas a una matriz; mostrar promedio por
    **alumno** (fila) y por **materia** (columna), el **mejor promedio** y un
    **ranking** de promedios ordenado.
    Esta versión usa `ArrayList<ArrayList<Float>>` y `Comparator.reverseOrder()`
    (contenido extra).
42. **★** Misma consigna que el 41, pero usando **solo lo visto**: `ArrayList<Float>`
    para cada alumno, matriz, vectores y `Collections.sort()`. El ranking se muestra
    de mayor a menor recorriendo la lista ordenada al revés.
43. **★** PASE COMPLETO: cargar un vector de F*C enteros → `ArrayList` → matriz
    F×C → vector con la suma de cada fila → `ArrayList` ordenado → buscar un
    valor y mostrar su posición.

---

## Cómo usar el proyecto

1. Elegí el número en el menú y probá el ejercicio con datos chicos
   (2×2, 3 elementos) para validar la lógica.
2. Leé los comentarios de cada método: explican *por qué* se hace cada paso.
3. Consultá `CHULETA_ESTRUCTURAS.md` para las conversiones, los métodos de
   `ArrayList` y las trampas típicas.
4. Antes del final, intentá reescribir los ejercicios 32 a 43 sin mirar el código.
