Parte 4

Para identificar si ocurren fallos al momento de usar act debemos ver los logs que aparecen en la terminal, ya que esta nos proporciona toda la informacion sobre lo que esta pasando, 


[Java CI/build]   ✅  Success - Complete job
[Java CI/build] 🏁  Job succeeded

Este es el mensaje de un run exitoso


[Java CI/build] 🏁 Job failed Error: Job 'build' failed

Este es el mensaje de un run fallido

En el mensaje de run fallido se ve que uno de los trabajos fallo. si esto pasa en uno de los primeros trabajos los que siguen despues de ese no se ejecutaran, los trabajos fallan porque se encuentran errores o por las reglas que colocamos en nuestras herramientas de cobertura

Parte 5

Existen herramientas para detectar codigo generado por Inteligencia Artificial, como GPTZERO, pero tambien existen otros metodos como revisar otros trabajos del autor o investigando el codigo y mirar si el codigo tiene muchos comentarios o que estos sean muy descriptivos.


No se puede aseguar 100% autoria del codigo ya que los modelos de inteligencia artificial son entrenados en codigo hecho por humanos, asi que sus resultados pareceran hechos por un humano.

Algunas politicas que me parecen razonables son que se reconozcan las Inteligencias Artificales como una herramienta muy poderosa al momento de pedir informacion o explicaciones de temas complejos o para revisar errores y mejorar calidad, mas no sea permitido que sean usadas para generar 100% el codigo de un trabajo sin ningun analisis propio, o que talvez el estudiante deba declarar donde uso las herramientas de IA y que se genero.