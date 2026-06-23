
# practica01 - CRUD de Suculentas

## Ejecutar local
1. Abrir MySQL Workbench y ejecutar `sql/crear_base_datos.sql`.
2. Ejecutar `mvn spring-boot:run`.
3. Abrir `http://localhost:91`.

## Aiven
Cambiar en `application.properties` el host, puerto, usuario y clave de Aiven. Si Aiven exige SSL, usar `sslMode=REQUIRED`.

## Firebase
Subir imágenes a Firebase Storage y pegar el enlace público en el campo `ruta_imagen`.

## GitHub
```bash
git init
git add .
git commit -m "Practica 01 CRUD de suculentas"
git branch -M main
git remote add origin URL_DE_TU_REPOSITORIO
git push -u origin main
```

## Entrega
Comprimir sin la carpeta `target`.
