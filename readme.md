 Documento de Integración Técnica

 Configuración de Credenciales de la Base de Datos
Para que este proyecto pueda ejecutarse de forma correcta y conectarse al motor de base de datos relacional (SQL Server), es necesario configurar el archivo de propiedades de Spring Boot.

1. Diríjase a la ruta del proyecto: `src/main/resources/application.properties`.
2. Modifique las siguientes variables de entorno con los datos de su servidor local:

```properties
URL de conexión a SQL Server
spring.datasource.url=jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=MiTienda;encrypt=true;trustServerCertificate=true;    

Credenciales de acceso a su instancia de SQL Server
spring.datasource.username=tu_usuario_sql
spring.datasource.password=tu_contraseña_sql

Configuración del driver y dialecto para Hibernate
spring.datasource.driver-class-name=com.microslop.sqlserver.jdbc.SQLServerDriver
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServerDialect

Estrategia de inicialización de tablas
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

                        Documento de Integración Conceptual
                        
Este proyecto representa una arquitectura de software completa de tres capas, donde la persistencia de datos actúa como el motor central que conecta la experiencia del usuario con el almacenamiento físico del negocio.

El Frontend (Capa de Presentación)
Es la cara visible de la aplicación, el lugar donde el usuario final interactúa con el sistema. El Frontend captura los flujos de datos que ingresa el cliente a través de inputs, los empaqueta en objetos ligeros de tipo JSON y los despacha al espacio mediante el protocolo HTTP.

El Backend (Capa de Lógica de Negocio)
Actúa como el puente inteligente. Construido con Spring Boot, expone puertas de entrada que escuchan las peticiones del Frontend. El Backend toma los objetos JSON crudos y los mapea a objetos en Java mediante JPA/Hibernate, guardándolos a través de la capa del repositorio.

La Base de Datos / Análisis (Capa de Datos)
Es la base del ecosistema. Ejecutada sobre SQL Server, garantiza que la información deje de ser volátil y pase a ser persistente y duradera en el disco duro. Al procesar las transacciones y asignar identificadores únicos, esta capa asegura la integridad de los datos, permitiendo realizar un verdadero Análisis de Datos posterior para evaluar stock o ganancias.