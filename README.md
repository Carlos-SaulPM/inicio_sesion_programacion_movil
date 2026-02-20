# SESION 3 - PROGRAMACIÓN MÓVIL

## Objetivo de la sesión

- Realizar un inicio de sesión de la forma tradicional, en forma local.

- Modular el proyecto en tres paquetes con su responsabilidad.
  - **activities**

    Contendra todas las actividades que se van a ocupar en la aplicación (Pantallas - vistas).

  - **models**

    Contiene todos los modelos (Clases) a utilizar en la aplicación.

  - **services**

    En este apartado se deben de consumir los servicios, por ejemplo, el consumo de alguna API, base de datos...

### Explicación de las clases en el paquete models

Todos tiene sus setters y getters respectivamente.

#### InicioDeSesionModel

Modelo que nos permite crear un objeto con los atributos de **usuario y contrasena**

```mermaid
classDiagram
  InicioDeSesionModel: -String usuario
  InicioDeSesionModel: -String contrasena
  InicioDeSesionModel: +getUsuario()
  InicioDeSesionModel: +setUsuario()
  InicioDeSesionModel: +getContrasena()
  InicioDeSesionModel: +setContrasena()
```

#### TokenModel

Esta clase simula el generador de token, que servirar para autenticar al usuario. De momento solo es provisional y local.

Sus atributos son el **Token** y la **fecha**

```mermaid
classDiagram
  TokenModel: -String token
  TokenModel: -Date fecha
  TokenModel: +getFecha()
  TokenModel: +setFecha()
  TokenModel: +getToken()
  TokenModel: +setToken()
```

### Paquete services

La simulación de que estamos consumiendo una base de datos o manipulándola es en este apartado. Por practicidad se realiza de manera local y solo será una simulación sencilla.

```java
 public TokenModel iniciarSesion(InicioDeSesionModel inicioDeSesionModel){
        if(inicioDeSesionModel.getUsuario().equals("carlos@gmail.com")&& inicioDeSesionModel.getContrasena().equals("12345")){
            TokenModel tokenModel = new TokenModel("Token", new Date());
            return  tokenModel;
        }

        return null;
    }
```

### Paquete actividades

Aquí se realizan todas las vistas o actividades de la aplicación.
De momento se utilizan dos actividades:

- AboutActivity
- MenuActivity

#### AboutActivity

Solo se crea un método para que se enlace con el botón atras, esto se logra con el método finish. **Nos regresa a la última actividad mostrada**

```java
  public void atras(View view){
        finish();
    }
```

#### MenuActivity

Esta actividad tiene un botón que nos enviará a otra. Para lograr esto se realiza un método para enlazarlo al botón en su evento `onClick` y a trades de la clase Intent podemos lograr esto.

Se realiza un objeto de la clase Intent pasando como argumento el contexto actual `this` y posteriormente el class de la actividad a donde vamos a redireccionar. Se realiza la ejecución con el método `startActivity()`

```java
  public void irADetalle(View view){
        Intent intent = new Intent(this, AboutActivity.class);
        startActivity(intent);
    }
```
