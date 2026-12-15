# Taller AutoPlus

Aplicación de escritorio JavaFX para que el personal del Taller AutoPlus gestione los vehículos que atiende y sus reparaciones.

Autor: **Juan Antonio Díaz Castro**

Los datos viven solo en memoria: al arrancar se cargan unos datos de ejemplo (7 vehículos de 3 tipos, varios con reparaciones) y los cambios se pierden al cerrar la aplicación. No hay base de datos ni ficheros.

## Requisitos

- JDK 21 o superior
- Maven (el que incluye IntelliJ IDEA)

## Ejecución

**Desde IntelliJ IDEA**

1. Abrir la carpeta del proyecto (IntelliJ detecta el `pom.xml` y descarga las dependencias).
2. Ejecutar la clase `cesur.dam.g1.Launcher` (no `AppG1`).

**Desde la terminal**

```
mvn clean javafx:run
```

## Ventanas y navegación

```
                ┌──── «+ Nuevo vehículo» ────►  ALTA DE VEHÍCULO
                │                                │  Guardar / Cancelar
  PRINCIPAL ◄───┴────────────────────────────────┘
      │  ▲
      │  └──────── «Volver» ──────────────┐
      └── «Ver ficha» / doble clic ──►  FICHA DE VEHÍCULO
```

| Ventana | Historias |
|---|---|
| Principal | H1 Listado de vehículos · H2 Búsqueda · H3 Baja de vehículo · H4 Resumen |
| Alta de vehículo | H5 Alta de vehículo |
| Ficha de vehículo | H6 Ficha de vehículo · H7 Registrar reparación |

## Estructura del proyecto

```
src/main
├── java/cesur/dam/g1
│   ├── Launcher.java            main que se ejecuta
│   ├── AppG1.java               arranque de JavaFX: guarda el Stage, pone el icono y abre la principal
│   ├── common
│   │   ├── AppContext.java      singleton con un ObservableMap para compartir el vehículo seleccionado
│   │   └── SceneNavigator.java  cambia de escena y crea cada controlador pasándole el servicio
│   ├── controllers              un controlador por ventana (Main, Alta, Ficha)
│   ├── models                   Vehiculo y Reparacion (un vehículo tiene muchas reparaciones)
│   ├── repository               VehiculoRepository: guarda los datos en memoria y carga los de ejemplo
│   └── service                  TallerService: lógica de la aplicación (búsqueda, alta, baja, resumen...)
└── resources/cesur/dam/g1
    ├── style.css                hoja de estilos única (manual de estilo)
    ├── img                      logo e icono del taller
    └── views                    main-view, alta-view y ficha-view (diseñadas con Scene Builder)
```

## Arquitectura

```
Controller ──► TallerService ──► VehiculoRepository (ArrayList en memoria)
     ▲
     └──── AppContext ("vehiculo")  datos compartidos entre ventanas
```

- **Interfaz:** vistas FXML hechas con Scene Builder y sus controladores.
- **Datos:** `VehiculoRepository` mantiene la lista en memoria. Hay una única instancia del servicio (creada en `SceneNavigator`), así los datos no se pierden al cambiar de ventana.
- **Compartir datos:** la ventana principal guarda el vehículo seleccionado en `AppContext` y la ficha lo recupera comprobando antes `containsKey`.

## Manual de estilo

- Azul `#1F3A5F`: cabeceras y botones principales.
- Amarillo `#F5B700`: acciones destacadas («+ Nuevo vehículo», «Registrar») y elementos seleccionados.
- Títulos a 22 pt en negrita, subtítulos a 16 pt y texto a 14 pt.
- Logo «Taller AutoPlus» y nombre del alumno en la cabecera de todas las ventanas; el logo es también el icono de la ventana.
