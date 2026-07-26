# Table-Figs

Juego de mesa de escritorio para 2 jugadores, desarrollado en **Java Swing** sobre NetBeans como
proyecto de **Programación I** (UTN). Se juega en un tablero de **4×4**, con 16 fichas que
combinan 4 atributos (tamaño, color, forma y agujero). La mecánica central es que **el rival
elige qué ficha debe colocar el jugador en turno**, no la elige uno mismo.

> [!IMPORTANT]
> Antes de correr el proyecto hay que agregar dos librerías en NetBeans o el proyecto no
> compila:
>
> 1. **FlatLaf** (externa): clic derecho sobre la carpeta **Libraries** (debajo de *Test
>    Packages*) → **Add JAR/Folder...** → seleccionar el `.jar` de FlatLaf dentro de la carpeta
>    `Libraries/` del proyecto (junto a `src` y `build`).
> 2. **AbsoluteLayout** (viene con NetBeans): clic derecho sobre **Libraries** → **Add
>    Library...** → buscar `AbsoluteLayout` en la lista.
>
> Si alguna de las dos no aparece después de agregarla, correr **Clean and Build**; si sigue sin
> aparecer, reiniciar NetBeans (AbsoluteLayout suele activarse recién después de reiniciar el
> IDE).

## Requisitos

| Requisito | Detalle |
|---|---|
| JDK | **23** (Project → Properties → Libraries → *Java Platform*) |
| IDE | NetBeans, con las librerías del paso anterior agregadas |

Si el *Java Platform* del proyecto no está en JDK 23, el proyecto da errores de compatibilidad al
compilar.

## Librerías utilizadas

### FlatLaf
- **Qué es:** una librería de *Look & Feel* para Swing que reemplaza la apariencia por defecto
  (Metal/Nimbus) por un tema plano y moderno.
- **Para qué se usa acá:** aplica el tema oscuro `FlatDarkLaf` a toda la interfaz del juego, una
  sola vez, al arrancar la aplicación:
  ```java
  com.formdev.flatlaf.FlatDarkLaf.setup();
  ```
- **Ventaja de usarla:** da una interfaz oscura y consistente en todas las ventanas (tablero y
  diálogo de nombres) sin tener que programar un *Look & Feel* propio ni estilizar cada
  componente Swing a mano.

### AbsoluteLayout
- **Qué es:** el administrador de diseño de NetBeans que ubica cada componente por coordenadas
  fijas (x, y, ancho, alto) en vez de organizarlos en filas/columnas como otros *layouts*.
- **Para qué se usa acá:** además de diseñar visualmente el tablero y la bandeja de fichas en el
  editor de NetBeans, se usa en tiempo de ejecución para centrar cada ficha dentro de su casilla
  al soltarla y para devolverla a su posición original al reiniciar la partida:
  ```java
  contenedor.add(ficha, new org.netbeans.lib.awtextra.AbsoluteConstraints(x, y, w, h));
  ```
- **Ventaja de usarla:** da control exacto sobre la posición en píxeles de cada ficha, algo que
  layouts como `BorderLayout` o `GridLayout` no permiten y que es indispensable para que el
  arrastrar-y-soltar (*drag and drop*) de las fichas funcione sobre el tablero.
