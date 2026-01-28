# Levantar proyecto Java — guía rápida

## Requisitos
- JDK instalado (recomendado: OpenJDK 11 o 17).
- PATH con `java` y `javac`.
- Permiso de escritura sobre `inventario.txt` si el programa lo modifica.
- Desde la raíz del proyecto: `/home/daniel/work/ucv/inge/practica-java`.

---

## Comprobar si Java/JDK están instalados
Abrir terminal y ejecutar:
```bash
java -version
javac -version
which java
which javac
echo $JAVA_HOME
```
Comprobación adicional (Debian/Ubuntu):
```bash
dpkg -l | grep -E 'openjdk|oracle-java' || apt list --installed | grep openjdk
```
Fedora/CentOS:
```bash
rpm -qa | grep -i jdk
```
Si usas SDKMAN:
```bash
sdk current java
```

---

## Instalar JDK (ejemplos)
Ubuntu/Debian:
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```
Fedora:
```bash
sudo dnf install java-17-openjdk-devel
```
Arch:
```bash
sudo pacman -S jdk-openjdk
```
macOS (Homebrew):
```bash
brew install openjdk@17
```
SDKMAN (multiversión):
```bash
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install java 17.0.##-open
```

---

## Configurar JAVA_HOME (ejemplo)
```bash
# localizar javac
readlink -f "$(which javac)"
# luego en ~/.bashrc o ~/.profile
export JAVA_HOME="/ruta/a/jdk"   # p.ej. /usr/lib/jvm/java-17-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
# aplicar cambios
source ~/.bashrc
```

---

## Compilar y ejecutar el proyecto
Desde la raíz del proyecto:

Compilar colocando .class en `out`:
```bash
javac -d out Main.java controlador/*.java modelo/*.java vista/*.java
```
Ejecutar:
```bash
java -cp out Main
```

Si hay paquetes o muchas clases, compilar todo recursivamente:
```bash
javac -d out $(find . -name "*.java")
java -cp out Main
```

Alternativa rápida (genera .class junto a los .java):
```bash
javac Main.java controlador/*.java modelo/*.java vista/*.java
java Main
```

---

## Permisos de archivo
Si el programa escribe en `inventario.txt`:
```bash
ls -l inventario.txt
chmod u+w inventario.txt   # si hace falta
```

---

## Uso desde VS Code / IDE
- Abrir la carpeta del proyecto en VS Code.
- Instalar Java Extension Pack.
- Ejecutar `Main.java` desde la vista de ejecución o usar la configuración de launch.

---

## Notas finales
- Si `java`/`javac` no se encuentran, instalar JDK y configurar PATH/JAVA_HOME.
- `.gitignore` del proyecto ya excluye la carpeta `out`.
