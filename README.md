- Parte 1

1.La diferencia es que CI (Continuous deployment) se encarga de construir, compilar y testear el codigo para asegurar que su comportamiento es el correcto yel CD (Continuous Deployment) es la etapa que sigue del CI, donde el sistema empaqueta el codigo, lo prepara y tambien lo puede desplegar automaticamente

2 Lenguaje: Java 17 LTS (Long Term Support) Utilize este lenguaje porque es compatible con las otras herramientas que se usan en las pruebas

Linter: Checkstyle

-Es popular para proyectos en Java
-Se integra de manera nativa con Maven
-asegura un estilo de Codigo consistente

Herramienta de Cobertura: JaCoCo

-Es el estandar para proyectos en Java
-Genera reportes automaticos durante el proceso de build
-Soporta reglas que cancelan un Job si no se cumplen estas reglas

3.

Umbral minimo de cobertura : 70%

Utilize este umbral ya que me parecio una cantidad razonable, ya que este proyecto es pequeño y tiene pocas clases, ya que un valor superior requeriria pruebas redundantes o que cubren codigo trivial, con 70 % es mas que suficiente para probar los casos de exito y el manejo de los errores

Parte 3

Act es una herramienta que nos permite ejecutar los workflows de GItHub Actions sin tener que subir los cambios a un repositorio, este simula el entorno de GitHub Actions usando contenedores Docker. por lo que es necesario que este sea instalado y debe estar corriendo

Los comandos que ejecutan el workflow localmente son: 

act, ejecuta el workflow completo

act -j *nombre_de_trabajo* , por si se quiere ejecutar un job en especifico

