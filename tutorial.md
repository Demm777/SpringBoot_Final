# Tutorial

# Project initializr
### Project
- [x] maven
### Languaje
- [x] Java
### Spring boot
- [x] 4.1.1
### Project metadata
#### Group
- [x] com.nombre1
#### Artifact
- [x] nombre2
#### Package name
- [x] com.nombre1.nombre2
### Packaging
- [x] Jar
### Configuration
- [x] Properties
### Java
- [x] 25 (su version "cmd: java -version")

## Dependencias
### Spring Data JPA
Persist data in SQL stores with Java Persistence API using Spring Data and Hibernate.
### Sping Web
Build web, including RESTful, applications using Spring MVC. Uses Apache Tomcat as the default embedded container.
### MySQL Driver
MySQL JDBC driver.
### Thymeleaf
A modern server-side Java template engine for both web and standalone environments. Allows HTML to be correctly displayed in browsers and as static prototypes

## Iniciar proyecto
- Spring boot dashboard / Apps / project (vs code extension)
- navegador: localhost:8080 (puerto asignado en application.properties)


### comando para ejecutar:
```text
.\mvnw.cmd spring-boot:run
```
### crea los crud automáticamente heredando del jparepostory, hace todo
src\main\java\com\products\ejercicio\repository\CategoriaRepository.java
```text
JpaRepository<Categoria, Integer>
```
# Arquitectura
### application.properties
src\main\resources\application.properties

### templates (p web)
src\main\resources\templates

### Project
src\main\java\com\products\ejercicio

# Etiquetas Spring
### @GetMapping("path")
Endpoint GET
ejemplo:
```text
 @GetMapping("/categorias")
    public String listarCategorias(Model model){
        model.addAttribute("listaCategorias", categoriaService.listarCategorias());
        return "viewCategorias";
    }
```
### PostMapping
Endpoint POST
ejemplo:
```text
@PostMapping("/categorias/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria){
        categoriaService.guardarCategoria(categoria);
        return "redirect:/categorias";
    }
```
### @ModeladdAttribute
captura los datos del formulario y los convierte en un tipo Categoria
```text
 public String guardarCategoria(@ModelAttribute Categoria categoria)
```
### redirect/:
redirije hacia /categorias
```text
 return "redirect:/categorias";
```

### PathVariable
reconoce la variable que hay en el path{id} 
```
@GetMapping("/categorias/editar/{id}")
    public String mostrarFormularioEditarCategoria(@PathVariable("id") int id, Model model);
```

### RequestMapping ("/categorias")
ruta principal del controller en cada @Get/PostMapping

# HTML & spring
### xmlns
para usar la libreria thymelaaf en html
```
<meta xmlns="http://www.thymeleaf.org" charset="UTF-8">
```
### "th:href"
(categorias/nueva) crea un nuevo objeto para el formulario
```
<a th:href="@{/categorias/nueva}">Nueva categoria</a>
```
### th:each
foreach para th
```
<tr th:each="cat : ${listaCategorias}">
                <td th:text="${cat.idCategoria}">ID</td>
                <td th:text="${cat.nombre}">Nombre</td>
                <td th:text="${cat.descripcion}">Descripcion</td>
```
### botones/enlaces
enlace que funciona como accion ("guardar" desde controller)
```
<a th:href="@{/categorias/editar/{id}(id=${cat.idCategoria})}">Editar</a>
<a th:href="@{/categorias/eliminar/{id}(id=${cat.idCategoria})}">Eliminar</a>
```
### th:if
```
<tr th:if="${#lists.isEmpty(listaCategorias)}">
                <td colspan="4">no hay categorias registradas</td>
            </tr>
```
### th:text
verifica si es una nueva clase Cat, para crear o editar
```
<h1 th:text="${categoria.idCategoria ==0} ? 'Nueva Categoria' : 'Editar Categoria'">Formulario Categoria</h1>
```











_______________________________________________________________________________________________________
#  - Pruebas - 
> linea
>> linea
 1. lista
 2. lista 2
    1. lista
- lista
- lista 2
* lista 3
+ lista 4
  
imagen:
![Gogle logo](/articleAssets/2023-06/markdown-crash-course/Google_Normal.png)
![Relative](/img.jpg)

- [ ] checklist
- [x] check

|   tabla | tabla  | tabla     |
| ------: | :----: | :-------- |
| derecha | centro | izquierda |
# h1
## h2
### h3
#### h4
##### h5
###### h6

parrafos

rompe <br>linea

links:
[Label](https://google.com)

[Relative](/other-page)

[Id](#my-id)

<https://google.com>

https://extended.com

lineas
---
separadores
***
mas de 3
________

texto en **negrita**
texto en __negrita2__
texto en *italic*
texto en _italic2_

***italic y bold***

texto ~~tachado~~
texto <mark>subrayado</mark>
texto <sub>pequeño</sub>

win+.= emoji: 🤣

```
codigo copiable
```

