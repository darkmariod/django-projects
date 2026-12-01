# Instalación en macOS (Apple Silicon)

Objetivo: el entorno más liviano posible. Nada de IntelliJ, Eclipse ni NetBeans (cada uno ocupa entre 1 y 3 GB).

## 1. JDK 21 (LTS) con Homebrew — ~300 MB

```bash
brew install openjdk@21
```

Agregar al `PATH` (en `~/.zshrc`):

```bash
export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"
export JAVA_HOME="/opt/homebrew/opt/openjdk@21"
```

Verificar:

```bash
java -version
javac -version
```

## 2. Editor: Neovim + LazyVim — ~150 MB extra

Neovim ya está instalado. Activar el soporte de Java en LazyVim:

1. Abrir Neovim y ejecutar `:LazyExtras`.
2. Activar `lang.java` (instala `jdtls` con Mason: autocompletado, errores y refactors).
3. Reiniciar Neovim.

Ejecutar el archivo actual desde Neovim:

```vim
:!java %
```

## 3. Alternativa sin disco: GitHub Codespaces

Desde el repositorio en GitHub: **Code → Codespaces → Create codespace on main**. Abre VS Code en el navegador con Java disponible. El plan gratuito incluye horas mensuales suficientes para 2 horas diarias de estudio con la máquina más pequeña (verificar el límite actual en la configuración de facturación de GitHub).

## 4. Limpieza de disco útil

```bash
brew cleanup --prune=all
```
