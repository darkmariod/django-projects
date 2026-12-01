# Instalación en Arch Linux

## 1. JDK 21 (LTS)

```bash
sudo pacman -S jdk21-openjdk
```

Seleccionar la versión por defecto:

```bash
archlinux-java status
sudo archlinux-java set java-21-openjdk
```

Verificar:

```bash
java -version
javac -version
```

## 2. Editor: Neovim + LazyVim

```bash
sudo pacman -S neovim git ripgrep fd unzip
git clone https://github.com/LazyVim/starter ~/.config/nvim
```

Dentro de Neovim: `:LazyExtras` → activar `lang.java` → reiniciar.

## 3. Clonar este repositorio

```bash
git clone git@github.com:darkmariod/django-projects.git
```
