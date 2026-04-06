# 🔧 El Tornillo Feliz - Backend API

[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.14-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-green.svg)](https://www.mongodb.com/cloud/atlas)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

> Sistema de gestión de inventario y contabilidad para ferreterías. API RESTful desarrollada con Spring Boot y MongoDB Atlas.

## 📋 Tabla de Contenidos

- [Descripción](#descripción)
- [Características](#características)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación](#instalación)
- [Configuración](#configuración)
- [Endpoints de la API](#endpoints-de-la-api)
- [Ejemplos de Uso](#ejemplos-de-uso)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Pruebas](#pruebas)
- [Despliegue](#despliegue)
- [Contribución](#contribución)
- [Autor](#autor)
- [Licencia](#licencia)

## 📝 Descripción

**El Tornillo Feliz** es un sistema backend completo para la gestión de inventario de una ferretería. Permite administrar productos, controlar stock, gestionar ventas y compras, y generar reportes básicos de balance.

Este proyecto resuelve los problemas comunes de las ferreterías tradicionales:
- ❌ Errores en registros manuales
- ❌ Productos duplicados o faltantes
- ❌ Pérdida de ingresos por falta de control
- ❌ Confusión contable

### Solución implementada:
- ✅ Control en tiempo real de cantidades y precios
- ✅ Historial organizado de movimientos
- ✅ Identificación clara de pérdidas y ganancias
- ✅ Reportes visuales para toma de decisiones

## ✨ Características

| Módulo | Funcionalidades |
|--------|----------------|
| **Inventario** | ➕ Agregar productos<br>✏️ Editar cantidades/precios<br>🗑️ Eliminar productos<br>📋 Listar productos<br>⚠️ Alertas de stock bajo |
| **API REST** | 🔌 Endpoints documentados<br>🔄 CRUD completo<br>📊 Respuestas JSON |
| **Base de Datos** | ☁️ MongoDB Atlas (nube)<br>📁 Colecciones optimizadas<br>⚡ Alta disponibilidad |

## 🛠️ Tecnologías

| Componente | Tecnología | Versión |
|------------|------------|---------|
| **Lenguaje** | Java | 11 |
| **Framework** | Spring Boot | 2.7.14 |
| **Base de Datos** | MongoDB Atlas | 6.0+ |
| **Driver MongoDB** | Spring Data MongoDB | - |
| **Build Tool** | Maven | 3.9+ |
| **IDE** | VS Code / IntelliJ | - |

### Dependencias principales:
```xml
- spring-boot-starter-web
- spring-boot-starter-data-mongodb
- spring-boot-starter-validation
- spring-boot-devtools
- lombok (opcional)

📋 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:
bash

☑️ Java 11 o superior
   java -version

☑️ Maven 3.9+
   mvn -version

☑️ MongoDB Atlas cuenta (gratuita)
   https://www.mongodb.com/cloud/atlas

☑️ Git (opcional, para clonar)
   git --version

🚀 Instalación
1. Clonar el repositorio
bash

git clone https://github.com/mipa57/Tornillo-feliz.git
cd Tornillo-feliz

2. Configurar MongoDB Atlas

    Crea una cuenta en MongoDB Atlas

    Crea un cluster gratuito

    Crea una base de datos llamada inventario

    Obtén tu cadena de conexión

3. Configurar variables de entorno

Crea un archivo application.properties en src/main/resources/:
properties

# MongoDB Atlas Connection
spring.data.mongodb.uri=mongodb+srv://TU_USUARIO:TU_CONTRASEÑA@ferreteriafeliz.d84tqyy.mongodb.net/inventario?retryWrites=true&w=majority
spring.data.mongodb.database=inventario

# Server Configuration
server.port=8080

# Logging
logging.level.org.springframework.data.mongodb=DEBUG

4. Compilar y ejecutar
bash

# Limpiar proyecto
mvn clean

# Compilar
mvn compile

# Ejecutar aplicación
mvn spring-boot:run

5. Verificar que funciona

Abre tu navegador en:
text

http://localhost:8080/api/productos

Deberías ver: [] (arreglo vacío de productos)
🔗 Endpoints de la API
Productos
Método	Endpoint	Descripción	Cuerpo de la solicitud
GET	/api/productos	Obtener todos los productos	-
GET	/api/productos/{id}	Obtener producto por ID	-
GET	/api/productos/bajo-stock	Obtener productos con stock bajo	-
POST	/api/productos	Crear nuevo producto	JSON de producto
PUT	/api/productos/{id}	Actualizar producto	JSON de producto
DELETE	/api/productos/{id}	Eliminar producto	-
Transacciones (próximamente)
Método	Endpoint	Descripción
POST	/api/ventas	Registrar una venta
POST	/api/compras	Registrar una compra
GET	/api/balance	Obtener balance diario
GET	/api/historial	Historial de transacciones
📦 Modelo de Datos
Producto
json

{
  "id": "67f2a1b3c4d5e6f7g8h9i0j1",
  "codigo": "TOR-001",
  "nombre": "Martillo",
  "cantidad": 50,
  "precioVenta": 15990,
  "precioCompra": 8500,
  "stockMinimo": 10,
  "fechaRegistro": "2026-04-05T22:44:33.724"
}

💻 Ejemplos de Uso
Crear un producto (POST)

Petición:
bash

curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "codigo": "TOR-001",
    "nombre": "Martillo",
    "cantidad": 50,
    "precioVenta": 15990,
    "stockMinimo": 10
  }'

Respuesta:
json

{
  "id": "67f2a1b3c4d5e6f7g8h9i0j1",
  "codigo": "TOR-001",
  "nombre": "Martillo",
  "cantidad": 50,
  "precioVenta": 15990,
  "stockMinimo": 10,
  "fechaRegistro": "2026-04-05T22:44:33.724",
  "bajoStock": false
}

Listar todos los productos (GET)
bash

curl http://localhost:8080/api/productos

Eliminar un producto (DELETE)
bash

curl -X DELETE http://localhost:8080/api/productos/67f2a1b3c4d5e6f7g8h9i0j1

📁 Estructura del Proyecto
text

tornillo-feliz/
├── src/
│   ├── main/
│   │   ├── java/com/ferreteria/
│   │   │   ├── TornilloFelizApplication.java
│   │   │   ├── controller/
│   │   │   │   └── ProductoController.java
│   │   │   ├── model/
│   │   │   │   └── Producto.java
│   │   │   ├── repository/
│   │   │   │   └── ProductoRepository.java
│   │   │   └── service/
│   │   │       └── ProductoService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md

🧪 Pruebas
Probar con Postman

    Importa la colección de Postman (próximamente)

    O prueba manualmente:

Prueba	Método	URL
Crear producto	POST	http://localhost:8080/api/productos
Listar productos	GET	http://localhost:8080/api/productos
Eliminar producto	DELETE	http://localhost:8080/api/productos/{id}
Probar con Thunder Client (VS Code)

    Instala la extensión "Thunder Client"

    Crea una nueva solicitud

    Configura método y URL

    Haz clic en "Send"

🌐 Despliegue
Opción 1: Render (recomendado)

    Crea una cuenta en Render

    Conecta tu repositorio de GitHub

    Configura:

        Environment: Java 11

        Build Command: mvn clean compile

        Start Command: mvn spring-boot:run

Opción 2: Railway

    Crea cuenta en Railway

    Conecta con GitHub

    Despliegue automático

Opción 3: Local (para desarrollo)
bash

java -jar target/tornillo-feliz-1.0.0.jar

🤝 Contribución

Las contribuciones son bienvenidas. Por favor:

    Fork el proyecto

    Crea tu rama (git checkout -b feature/nueva-funcionalidad)

    Commit tus cambios (git commit -m 'feat: agregar nueva funcionalidad')

    Push a la rama (git push origin feature/nueva-funcionalidad)

    Abre un Pull Request

👨‍💻 Autor

Gustavo Bejarano (mipa57)

    GitHub: @mipa57

    Proyecto: Tornillo-feliz

🙏 Agradecimientos

    Spring Boot team por el excelente framework

    MongoDB por el servicio gratuito de Atlas

    Comunidad de VS Code por las extensiones

📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo LICENSE para más detalles.
📊 Estado del Proyecto

https://img.shields.io/badge/status-en%2520desarrollo-yellow
https://img.shields.io/github/last-commit/mipa57/Tornillo-feliz
https://img.shields.io/tokei/lines/github/mipa57/Tornillo-feliz
🎯 Próximas Funcionalidades

    Módulo de ventas

    Módulo de compras

    Balance diario/mensual

    Reportes en PDF

    Gráficos de ventas

    Autenticación de usuarios

    Frontend web completo

📞 Contacto 3012475687

¿Preguntas o sugerencias? Abre un issue en GitHub.

Hecho con ❤️ para ferreterías tradicionales

"El Tornillo Feliz - Porque tu negocio merece un sistema que no se pierda ningún tornillo" 🔧