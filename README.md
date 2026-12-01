LlanquihueTourApp – Semana 6
Descripción
Actividad de Desarrollo Orientado a Objetos I: servicios turísticos de Llanquihue Tour.

Estructura del proyecto
text
LlanquihueTour_ReinerTurra_Semana6
├── src
│   ├── model
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── PaseoLacustre.java
│   │   └── ExcursionCultural.java
│   ├── data
│   │   └── GestorServicios.java
│   └── ui
│       └── Main.java
├── nbproject
├── build.xml
├── manifest.mf
└── README.md
```

## Clases implementadas

* `ServicioTuristico`: superclase con `nombre` y `duracionHoras`.
* `RutaGastronomica`: subclase con `numeroDeParadas`.
* `PaseoLacustre`: subclase con `tipoEmbarcacion`.
* `ExcursionCultural`: subclase con `lugarHistorico`.
* `GestorServicios`: crea dos instancias de cada subclase y las muestra por consola.
* `Main`: inicia la demostración llamando a `mostrarServiciosPrueba()`.
