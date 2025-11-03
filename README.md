# Proyecto Programación Orientada a Objetos  
**Universidad Politécnica Salesiana**  

Objetivo del Proyecto
Desarrollar un sistema orientado a objetos en Java que gestione diferentes tipos de contenido audiovisual, aplicando principios fundamentales de POO como herencia, asociación, agregación y composición.

Funcionalidad General
El programa permite:
- Crear distintos tipos de contenido audiovisual.
- Asociar actores con películas (Agregación).
- Componer temporadas dentro de series (Composición).
- Asociar investigadores a documentales (Asociación).
- Ampliar el sistema con nuevas subclases (`Cortometraje` y `VideoEducativo`).

lases implementada
Superclase | `ContenidoAudiovisual` | Base para todo contenido audiovisual |
Subclases | `Pelicula`, `SerieDeTV`, `Documental`, `Cortometraje`, `VideoEducativo` | Tipos de contenido audiovisual |
Clases asociadas | `Actor`, `Temporada`, `Investigador` | Soporte para relaciones POO |

Relaciones POO
Pelicula — Actor | Un actor puede actuar en muchas películas | **Agregación** |
SerieDeTV — Temporada | Una serie está compuesta por temporadas | **Composición** |
Documental — Investigador | Un investigador participa en documentales | **Asociación** |

Ejecución del Proyecto

 Requisitos
- Java JDK 8 o superior
- Eclipse o IntelliJ (recomendado)

Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/proyecto-poo-uni1a-ups.git
cd proyecto-poo-uni1a-ups
