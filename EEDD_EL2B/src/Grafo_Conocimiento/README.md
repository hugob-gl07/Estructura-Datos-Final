=====================================================
SISTEMA DE GESTIÓN DE CONOCIMIENTO RDF V2.0
=====================================================


[TEST INTEGRIDAD] Añadiendo duplicado:
Aviso: El vértice [Albert Einstein] ya existe en el grafo.
[TEST INTEGRIDAD] Añadiendo arco duplicado:
Aviso: La relación ya existe.
--- BASE DE CONOCIMIENTO RDF ---
[Albert Einstein] --(nace_en)--> [Ulm (Alemania)]
[Marie Curie] --(nace_en)--> [Varsovia (Polonia)]
[Albert Einstein] --(estudia)--> [Física]
[Marie Curie] --(estudia)--> [Física]
[Marie Curie] --(estudia)--> [Química]
[Albert Einstein] --(gana)--> [Premio Nobel]
[Marie Curie] --(gana)--> [Premio Nobel]
[Albert Einstein] --(trabaja_en)--> [Universidad de Praga]
[Marie Curie] --(trabaja_en)--> [Universidad de la Sorbona]

--- ANÁLISIS DE RED ---
¿Es el grafo conexo?: SÍ
Grado de relevancia (Entrada) de 'Premio Nobel': 2
Grado de actividad (Salida) de 'Marie Curie': 5

--- EJECUTANDO DIJKSTRA: De Curie a Ulm ---
No existe camino directo entre estos puntos.


--- EJECUTANDO KRUSKAL (Árbol de Recubrimiento Mínimo) ---
Simplificando la red de conocimiento para evitar redundancias...
[Mantener] Marie Curie --(gana)--> Premio Nobel [coste: 0.5]
[Mantener] Albert Einstein --(gana)--> Premio Nobel [coste: 1.0]
[Mantener] Marie Curie --(trabaja_en)--> Universidad de la Sorbona [coste: 1.0]
[Mantener] Albert Einstein --(estudia)--> Física [coste: 2.0]
[Mantener] Marie Curie --(estudia)--> Química [coste: 2.0]
[Mantener] Albert Einstein --(trabaja_en)--> Universidad de Praga [coste: 3.0]
[Mantener] Albert Einstein --(nace_en)--> Ulm (Alemania) [coste: 5.0]
[Mantener] Marie Curie --(nace_en)--> Varsovia (Polonia) [coste: 5.0]
Coste total de la infraestructura mínima: 19.5

--- TEST DE ISLAS DESCONECTADAS ---
Añadido 'Marte' sin conexiones...
¿Es el grafo conexo ahora?: NO

=====================================================
FIN DEL TEST DE ESTRUCTURAS
=====================================================

Process finished with exit code 0