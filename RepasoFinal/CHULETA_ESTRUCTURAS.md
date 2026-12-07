# CHULETA — PASAR DE UNA ESTRUCTURA A OTRA (Final)

Resumen de las conversiones que aparecen en `RepasoFinal` y las trampas típicas.

---

## 1. Las estructuras

| Estructura | Declaración | Tamaño | Recorrido |
|---|---|---|---|
| Vector | `int[] v = new int[n];` | fijo `v.length` | 1 `for` |
| Matriz | `int[][] m = new int[f][c];` | fijo `m.length` × `m[0].length` | 2 `for` |
| ArrayList | `ArrayList<Integer> l = new ArrayList<>();` | dinámico `l.size()` | 1 `for` o for-each |
| Lista de listas | `ArrayList<ArrayList<Integer>> l;` | dinámico | 2 `for` |

> Regla de oro: **`.length` es para arrays**, **`.size()` es para listas.**

---

## 2. Tabla de conversiones

### Vector → ArrayList
```java
int[] v = {10, 20, 30};
ArrayList<Integer> lista = new ArrayList<>();
for (int x = 0; x < v.length; x++) {
    lista.add(v[x]);        // autoboxing: int -> Integer
}
```

### ArrayList → Vector
```java
int[] v = new int[lista.size()];
for (int x = 0; x < lista.size(); x++) {
    v[x] = lista.get(x);    // unboxing: Integer -> int
}
// Alternativa con objetos:
// Integer[] objetos = lista.toArray(new Integer[0]);
```

### Matriz → Vector (aplanar)
```java
int[] v = new int[filas * columnas];
int pos = 0;
for (int f = 0; f < filas; f++) {
    for (int c = 0; c < columnas; c++) {
        v[pos] = m[f][c];
        pos++;
    }
}
```

### Vector → Matriz (reshape)
```java
// Requisito: vector.length == filas * columnas
for (int x = 0; x < vector.length; x++) {
    m[x / columnas][x % columnas] = vector[x];
}
```
- `x / columnas` → fila (división entera).
- `x % columnas` → columna (resto).

### Matriz → ArrayList
```java
ArrayList<Integer> lista = new ArrayList<>();
for (int f = 0; f < filas; f++)
    for (int c = 0; c < columnas; c++)
        lista.add(m[f][c]);
```

### ArrayList → Matriz
```java
int[][] m = new int[filas][columnas];
for (int x = 0; x < lista.size(); x++) {
    m[x / columnas][x % columnas] = lista.get(x);
}
```

### Matriz → Lista de listas
```java
ArrayList<ArrayList<Integer>> l = new ArrayList<>();
for (int f = 0; f < filas; f++) {
    ArrayList<Integer> fila = new ArrayList<>();
    for (int c = 0; c < columnas; c++) {
        fila.add(m[f][c]);
    }
    l.add(fila);
}
```

### Lista de listas → Matriz
```java
int filas = l.size();
int columnas = l.get(0).size();
int[][] m = new int[filas][columnas];
for (int f = 0; f < filas; f++)
    for (int c = 0; c < columnas; c++)
        m[f][c] = l.get(f).get(c);
```

### Extraer fila / columna
```java
int[] fila = new int[columnas];
for (int c = 0; c < columnas; c++) fila[c] = m[F][c];

int[] columna = new int[filas];
for (int f = 0; f < filas; f++) columna[f] = m[f][C];
```

### Armar matriz desde vectores-fila
```java
int[][] nueva = { filaA, filaB };   // cada vector es una fila
```

---

## 3. ArrayList: métodos que hay que saber

| Método | Qué hace | Ejemplo |
|---|---|---|
| `add(d)` | agrega al final | `lista.add(5);` |
| `add(i, d)` | inserta en la posición `i` | `lista.add(0, 9);` |
| `get(i)` | lee la posición `i` | `lista.get(0);` |
| `set(i, d)` | reemplaza la posición `i` | `lista.set(0, 9);` |
| `size()` | cantidad de elementos | `lista.size();` |
| `remove(i)` | elimina la posición `i` | `lista.remove(0);` |
| `remove(objeto)` | elimina por contenido | `lista.remove("Ana");` |
| `removeIf(cond)` | elimina los que cumplen (extra) | `lista.removeIf(n -> n % 2 == 0);` |
| `contains(d)` | ¿está? | `lista.contains(5);` |
| `indexOf(d)` | posición o `-1` | `lista.indexOf(5);` |
| `isEmpty()` | ¿está vacía? | `lista.isEmpty();` |
| `addAll(otra)` | agrega todos los elementos | `lista1.addAll(lista2);` |
| `clear()` | vacía la lista | `lista.clear();` |
| `subList(desde, hasta)` | rango (sin incluir `hasta`) | `lista.subList(0, 3);` |
| `Collections.frequency(lista, d)` | cuántas veces aparece | `Collections.frequency(lista, 5);` |

> **Ojo con `remove`:** en un `ArrayList<Integer>`, `lista.remove(5)` elimina
> la **posición** 5. Para eliminar el **valor** 5 hay que usar
> `lista.remove(Integer.valueOf(5))`.

> **Ojo con `subList`:** el segundo índice no se incluye.
> `lista.subList(0, 3)` devuelve las posiciones 0, 1 y 2.

### Recorrer
```java
for (int x = 0; x < lista.size(); x++) {   // con índice
    System.out.println(lista.get(x));
}

for (Integer numero : lista) {             // for-each
    System.out.println(numero);
}
```

### Ordenar
```java
nombres.sort(Comparator.naturalOrder());             // A-Z
notas.sort(Comparator.reverseOrder());               // mayor a menor
Collections.sort(notas);                             // menor a mayor
Collections.sort(notas, Comparator.reverseOrder());  // mayor a menor
```

---

## 4. Matrices: posiciones clásicas

| Qué quiero | Código |
|---|---|
| Diagonal principal | `m[x][x]` |
| Diagonal secundaria | `m[x][(n-1) - x]` |
| Última fila | `m[filas-1][c]` |
| Última columna | `m[f][columnas-1]` |
| Vértices | `m[0][0]`, `m[0][cols-1]`, `m[filas-1][0]`, `m[filas-1][cols-1]` |

---

## 5. Métodos reutilizables (`Conversor`)

En vez de repetir los bucles en cada ejercicio, están escritos una sola vez
como métodos `static` en la clase `Conversor`. No hace falta crear objeto:

```java
int[] v = Conversor.matrizAVector(matriz);
int[][] m = Conversor.arrayListAMatriz(lista, filas, columnas);
ArrayList<Integer> l = Conversor.vectorAArrayList(vector);
```

| Quiero pasar... | Método |
|---|---|
| vector → ArrayList | `Conversor.vectorAArrayList(v)` |
| ArrayList → vector | `Conversor.arrayListAVector(l)` |
| vector → matriz | `Conversor.vectorAMatriz(v, filas, cols)` |
| matriz → vector | `Conversor.matrizAVector(m)` |
| matriz → ArrayList | `Conversor.matrizAArrayList(m)` |
| ArrayList → matriz | `Conversor.arrayListAMatriz(l, filas, cols)` |
| matriz → lista de listas | `Conversor.matrizAListaDeListas(m)` |
| lista de listas → matriz | `Conversor.listaDeListasAMatriz(ll)` |
| extraer fila / columna | `Conversor.filaDeMatriz(m, f)` / `Conversor.columnaDeMatriz(m, c)` |
| armar matriz con filas | `Conversor.matrizDesdeFilas(filaA, filaB)` |
| ordenar vector ↑ / ↓ | `Conversor.ordenarVectorMenorAMayor(v)` / `...MayorAMenor(v)` |
| ordenar lista ↑ / ↓ | `Conversor.ordenarListaMenorAMayor(l)` / `...MayorAMenor(l)` |

> Los métodos de conversión **devuelven** la estructura nueva (no modifican la
> original). Los de ordenar vector modifican el vector; los de lista devuelven
> una **copia** ordenada.

Probá el ejercicio **40** del menú para ver todo el paseo junto.

---

## 6. Errores típicos que hacen perder puntos

1. Usar `.length` en un ArrayList o `.size()` en un array.
2. Salirse del índice: el último es `length - 1` / `size() - 1`.
3. Convertir vector→matriz sin validar `filas * columnas == vector.length`.
4. Olvidar el auxiliar al intercambiar valores.
5. En vectores paralelos, mover solo uno de los dos.
6. Comparar `String` con `>` o `<` (hay que usar `compareTo`).
7. Confundir fila con columna: el primer índice es la fila.
8. Mezclar `nextInt()` con `nextLine()` sin limpiar el Enter.
9. Dividir enteros y esperar decimales: usar `(float) suma / cant`.
10. Modificar una lista con un `for-each` mientras la recorrés (usar `removeIf` o iterador).
11. Confundir `remove(indice)` con `remove(objeto)`. En `ArrayList<Integer>`,
    `lista.remove(5)` borra la posición 5; para borrar el valor 5 usá
    `lista.remove(Integer.valueOf(5))`.
12. Olvidar que `subList(desde, hasta)` **no incluye** el índice `hasta`.
13. Usar un índice inválido en `add(indice, elemento)`: el rango permitido es
    de `0` a `size()` (inclusive, porque `size()` agrega al final).
