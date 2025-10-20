# ORM (Object-Relational Mapping)

## Descripción
ORM (Object-Relational Mapping) es una técnica de programación que permite interactuar con bases de datos relacionales utilizando objetos en lugar de consultas SQL directas. Su objetivo principal es simplificar la manipulación de datos, reduciendo la complejidad de escribir SQL manualmente y mejorando la mantenibilidad del código.

Con ORM, las tablas de la base de datos se representan como **clases**, las filas como **objetos**, y las columnas como **atributos de esos objetos**. Esto permite trabajar con la base de datos utilizando el mismo paradigma orientado a objetos que en el resto del programa.

---

## Características principales
- Abstracción de SQL: Operaciones CRUD sin escribir SQL manual.
- Mapeo entre objetos y tablas.
- Soporte de relaciones entre entidades: uno a uno, uno a muchos y muchos a muchos.
- Portabilidad entre motores de bases de datos.
- Integración de validaciones y reglas de negocio en clases.

---

## Ventajas
- Código más limpio y mantenible.
- Reducción de errores en consultas SQL.
- Mayor productividad al trabajar con datos.
- Integración fácil con frameworks modernos.

---

## Desventajas
- Posible sobrecarga de rendimiento en operaciones complejas.
- Menor control sobre consultas SQL avanzadas.
- Dependencia del framework de ORM utilizado.

---

## Ejemplos de frameworks ORM
| Lenguaje | Frameworks |
|----------|------------|
| Java     | Hibernate, EclipseLink |
| Python   | SQLAlchemy, Django ORM |
| C#       | Entity Framework |
| PHP      | Doctrine, Eloquent |

---

## Conceptos clave
- **Entity (Entidad):** Representa una tabla en la base de datos.
- **Repository (Repositorio):** Encapsula la lógica de acceso a los datos.
- **Session / Context:** Administra la conexión y transacciones con la base de datos.
- **Lazy Loading / Eager Loading:** Estrategias para cargar datos relacionados.

---

## Ejemplo básico en Java (Hibernate)
```java
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "email")
    private String email;

    // Getters y setters
}
