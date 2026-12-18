# SIGH GR04 - Login en Java con MongoDB

Requisitos: JDK 21, Maven, MongoDB (puerto 27017), Payara 7.

1. Crear el usuario de prueba:  `mongosh mongo/01_usuarios.js`
2. Cargar departamentos:        `mongosh mongo/02_cargos.js`
3. Compilar:                    `mvn clean package`
4. Iniciar Payara:              `C:\payara7\bin\asadmin start-domain`
5. Desplegar:                   `C:\payara7\bin\asadmin deploy --force=true target\SIGH_MONGO_GR04.war`
6. Abrir:                       http://localhost:8080/SIGH_MONGO_GR04/

Usuario: `ADMIN`   Contraseña: `Admin123*`

En NetBeans: File > Open Project, elegir esta carpeta y ejecutar con Payara.
