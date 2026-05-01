=================================================
PREGUNTA 1: Camino mínimo entre A y B
=================================================
¿Cuál es el camino entre Marie Curie y Categoria Fisica?
No existe camino entre los nodos.

¿Cuál es el camino entre Max Born y Categoria Fisica?
Camino mínimo encontrado: Max Born -> Premio Nobel de Fisica -> Categoria Fisica

=================================================
PREGUNTA 2: Grafo disjunto vs conexo desde fichero
=================================================
Error al leer el fichero: datos_conexo.txt (El sistema no puede encontrar el archivo especificado)
datos_conexo.txt   → ¿Es disjunto? NO (conexo)
Error al leer el fichero: datos_disjunto.txt (El sistema no puede encontrar el archivo especificado)
datos_disjunto.txt → ¿Es disjunto? NO (conexo)

=================================================
PREGUNTA 3: Físico nacido en la misma ciudad que Einstein
=================================================
Físicos nacidos en Ulm:
- Max Born

=================================================
PREGUNTA 4: Tripleta Antonio + lugares de nacimiento
=================================================
Añadiendo: <persona:Antonio, nace_en, lugar:Villarrubia de los Caballeros>

Lugares de nacimiento registrados en el grafo:
- persona:Antonio nació en lugar:Villarrubia de los Caballeros
- Ernest Hemingway nació en Illinois
- Marie Curie nació en Varsovia
- Max Born nació en Ulm
- Albert Einstein nació en Ulm

Caminos recorridos para listar lugares de nacimiento:
Para cada persona → buscar tripleta con predicado 'nace_en' o 'nacio_en'
Ejemplo: Einstein → [nacio_en] → Ulm          (1 salto)
Ejemplo: Antonio  → [nace_en]  → Villarrubia  (1 salto)

=================================================
PREGUNTA 5: Tipos de nodos del grafo
=================================================
Nodos PERSONA (tienen predicado 'ocupacion'):
- Ernest Hemingway (Escritor)
- Marie Curie (Quimica)
- Max Born (Fisico)
- Albert Einstein (Fisico)
  Nodos LUGAR (aparecen como objeto de 'nacio_en' o 'nace_en'):
- lugar:Villarrubia de los Caballeros
- Illinois
- Varsovia
- Ulm
  Nodos PREMIO (aparecen como objeto de 'gano'):
- Premio Nobel de Literatura
- Premio Nobel de Quimica
- Premio Nobel de Fisica

=================================================
PREGUNTA 6: Ontología
=================================================
Una ontología define los TIPOS de nodos y relaciones permitidos en el grafo.
Relación con grafos: la ontología es el 'esquema' del grafo de conocimiento.

Ontología para este problema:
Clases    → Persona, Lugar, Premio, Categoria
Relaciones→ nacio_en(Persona,Lugar)
gano(Persona,Premio)
pertenece_a(Premio,Categoria)
ocupacion(Persona,String)

Con la ontología podríamos:
- Validar que solo Personas ganan Premios
- Validar que solo Lugares aparecen en nacio_en
- Hacer inferencias: si X gano Premio de Fisica → X es Fisico