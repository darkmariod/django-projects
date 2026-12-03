# Neovim (LazyVim): atajos esenciales

`Espacio` es la tecla líder (`<leader>`). Si presionas `Espacio` y esperas un segundo, aparece un menú (which-key) con todas las opciones.

## 1. Modos

| Tecla | Modo | Para qué |
|---|---|---|
| `Esc` o `Ctrl+c` | NORMAL | Moverse y dar órdenes (aquí pasas el 80% del tiempo) |
| `i` / `a` | INSERTAR | Escribir antes / después del cursor |
| `o` / `O` | INSERTAR | Nueva línea abajo / arriba |
| `v` / `V` | VISUAL | Seleccionar caracteres / líneas completas |
| `:` | COMANDO | Ejecutar comandos (`:w`, `:q`) |

## 2. Moverse (modo NORMAL)

```
        k
        ↑
  h  ←     →  l
        ↓
        j
```

| Tecla | Movimiento |
|---|---|
| `w` / `b` | Palabra siguiente / anterior |
| `e` | Final de la palabra |
| `0` / `$` | Inicio / final de la línea |
| `^` | Primer carácter no vacío de la línea |
| `gg` / `G` | Inicio / final del archivo |
| `Ctrl+d` / `Ctrl+u` | Media pantalla abajo / arriba |
| `{` / `}` | Párrafo (bloque) anterior / siguiente |
| `%` | Saltar a la llave o paréntesis pareja |
| `f` + letra | Saltar a esa letra en la línea (`;` repite) |
| `10j` | Bajar 10 líneas (número + movimiento) |
| `:42` | Ir a la línea 42 |

## 3. Editar (modo NORMAL)

La gramática de Vim es **verbo + movimiento**: `d` (borrar) + `w` (palabra) = `dw`.

| Tecla | Acción |
|---|---|
| `x` | Borrar un carácter |
| `dd` | Borrar (cortar) la línea |
| `dw` / `d$` | Borrar palabra / hasta el final de la línea |
| `ciw` | Cambiar la palabra completa bajo el cursor |
| `ci"` / `ci(` / `ci{` | Cambiar lo que está dentro de `""` / `()` / `{}` |
| `yy` | Copiar la línea |
| `p` / `P` | Pegar abajo / arriba |
| `u` / `Ctrl+r` | Deshacer / rehacer |
| `.` | Repetir la última acción |
| `>>` / `<<` | Indentar / desindentar |

## 4. Archivos y búsqueda

| Tecla | Acción |
|---|---|
| `Ctrl+s` | Guardar (atajo de tu configuración) |
| `:q` / `:wq` / `:q!` | Salir / guardar y salir / salir sin guardar |
| `Espacio e` | Explorador de archivos (en él, `a` crea un archivo) |
| `-` | Oil: editar la carpeta como si fuera texto |
| `Espacio Espacio` | Buscar archivo por nombre |
| `Espacio s g` | Buscar texto en todo el proyecto |
| `/texto` | Buscar en el archivo (`n` / `N` siguiente / anterior) |
| `Shift+h` / `Shift+l` | Buffer (archivo abierto) anterior / siguiente |
| `Espacio b d` | Cerrar el buffer actual |

## 5. Go y el autocompletado

| Tecla | Acción |
|---|---|
| `Ctrl+n` / `Ctrl+p` | Bajar / subir en el menú (modo INSERTAR) |
| `Enter` o `Ctrl+y` | Aceptar la sugerencia |
| `Ctrl+e` | Cerrar el menú |
| `Ctrl+Space` | Abrir el menú a mano (modo INSERTAR) |
| `K` | Documentación y tipo de lo que está bajo el cursor |
| `gd` | Ir a la definición |
| `gr` | Ver dónde se usa |
| `Espacio c a` | Acciones de código (arreglos rápidos) |
| `Espacio c r` | Renombrar en todo el proyecto |
| `] d` / `[ d` | Error siguiente / anterior |
| `Espacio c d` | Ver el error completo de la línea |

Ejecutar el proyecto: en la terminal, `go run .`. Al guardar (`:w`), `goimports` y `gofumpt` ordenan los imports y formatean el archivo solos.

| Tecla | Acción en Go |
|---|---|
| `Espacio d b` | Poner un punto de quiebre (breakpoint) |
| `Espacio d c` | Iniciar o continuar el depurador (delve) |
| `Espacio t t` | Ejecutar los tests del archivo |
| `Espacio t r` | Ejecutar el test más cercano al cursor |

## 6. Plan de práctica (10 minutos al inicio de cada sesión)

| Día | Práctica |
|---|---|
| 1 | Solo `h j k l`. Prohibido usar las flechas. |
| 2 | `w b e 0 $ gg G`: recorrer `00-pruebas/autocompletado/main.go` sin el mouse |
| 3 | `dd yy p u .`: duplicar y borrar líneas |
| 4 | `ciw ci" ci(`: cambiar textos dentro de comillas y paréntesis |
| 5 | `f`, `%`, `/`: saltos rápidos |
| 6 | `Espacio Espacio`, `Espacio e`, `Shift+h/l`: moverse entre archivos |
| 7 | `K gd Espacio c a`: navegar código Go |

**Juego para practicar:** dentro de Neovim, ejecuta `:VimBeGood` (ya está instalado en tu configuración). Elige `relative` o `hjkl` y practica 5 minutos.

**Tutorial incluido en Neovim:** ejecuta `:Tutor` (30 minutos, en inglés). Hazlo una vez completo.
