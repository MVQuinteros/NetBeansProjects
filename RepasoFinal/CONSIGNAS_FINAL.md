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

## PARTE C — ARRAYLIST (13 a 18)

13. Crear un `ArrayList<String>` de nombres, agregar N, mostrarlos y mostrar la
    cantidad total. Métodos: `add()`, `size()`, `get()`.
14. **★** Cargar N notas en un `ArrayList<Double>` y mostrar promedio,
    **máximo** y **mínimo** con `Collections`.
15. Cargar nombres, **buscar** uno con `contains()`/`indexOf()`, **reemplazarlo**
    con `set()` y **eliminar** otro con `remove()`.
16. **★** Cargar enteros en un `ArrayList<Integer>` y eliminar todos los **pares**
    con `removeIf()`.
17. **★** Ordenar un `ArrayList<String>` alfabéticamente y un `ArrayList<Double>`
    de mayor a menor (`Collections.sort` + `Comparator.reverseOrder`).
18. Representar una matriz 3×3 como `ArrayList<ArrayList<Integer>>`, mostrarla
    y sumar todos sus elementos.

---

## PARTE D — CONVERSIONES: “PASEAR” ENTRE ESTRUCTURAS (19 a 26)

> Esta es la parte central del final: el mismo dato viajando de una estructura a otra.

19. **★** `int[]` → `ArrayList<Integer>` → `int[]`.
20. **★** `ArrayList<Integer>` → `int[]`.
21. **★** `int[]` → `int[][]` (reshape F×C, validando que `F*C == vector.length`).
22. **★** `int[][]` → `int[]` (aplanar fila por fila).
23. `int[][]` → `ArrayList<Integer>`.
24. **★** `ArrayList<Integer>` → `int[][]`.
25. **★** `int[][]` → `ArrayList<ArrayList<Integer>>` → `int[][]`.
26. **★** Extraer una **fila** y una **columna** de una matriz a vectores,
    y armar una matriz nueva a partir de dos vectores-fila.

---

## PARTE E — INTEGRADORES TIPO EXAMEN (27 y 28)

27. **★** Cargar las notas de N alumnos en M materias guardando cada alumno
    en un `ArrayList<Double>`; pasarlas a una matriz; mostrar promedio por
    **alumno** (fila) y por **materia** (columna), el **mejor promedio** y un
    **ranking** de promedios ordenado.
28. **★** PASE COMPLETO: cargar un vector de F*C enteros → `ArrayList` → matriz
    F×C → vector con la suma de cada fila → `ArrayList` ordenado → buscar un
    valor y mostrar su posición.

---

## Cómo usar el proyecto

1. Elegí el número en el menú y probá el ejercicio con datos chicos
   (2×2, 3 elementos) para validar la lógica.
2. Leé los comentarios de cada método: explican *por qué* se hace cada paso.
3. Consultá `CHULETA_ESTRUCTURAS.md` para las conversiones y las trampas típicas.
4. Antes del final, intentá reescribir los ejercicios 19 a 28 sin mirar el código.
