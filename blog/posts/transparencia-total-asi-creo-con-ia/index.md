---
title: "Transparencia total: así creo con IA"
date: 2026-11-29
summary: "Este post nació en una llamada de voz con Claude mientras iba en moto. Cuento cómo creo con IA en el blog y en mis proyectos personales, qué delego, qué he roto por el camino y por qué firmo yo."
lang: es
translationKey: transparency-how-i-create-with-ai
tags: [ia, agentes, blog]
---

*Publiqué este post cuando el proyecto aún se llamaba ShogunAi. Ahora es Taxilane, y he puesto al día el nombre.*

Este post empezó encima de una moto. Me muevo y viajo en moto con un intercomunicador Cardo, y en uno de esos viajes abrí una llamada de voz con Claude y le conté tres ideas. Esta era una de ellas. La discutimos un rato: si era buena idea, si tenía sentido, si la comunidad de LinkedIn se me iba a echar al cuello por automatizar un blog y me iban a decir «vaya mierda de blog hecho con IA». Al final le pedí que me lo dejara como borrador en el correo, porque no tenía las manos libres.

Así que vamos con la transparencia total: cómo creo con IA, en el blog y en mis proyectos personales, qué parte pongo yo y qué parte pone la máquina.

## Asume que la IA y yo somos uno

No hubo un momento concreto, ha sido una evolución. En torno a 2023 empecé a trabajar estrechamente con lo que había entonces, ChatGPT y demás. Cuando aterricé en mi trabajo actual, en febrero de 2025, ya entré con muchas herramientas de IA de mi mano: Cursor y todo lo que estaba a mi alcance.

El punto de inflexión llegó en febrero de 2026, cuando mis jefes me apuntaron a una formación sobre IA. Muchos conceptos ya los conocía, pero no de forma tan profunda y estructurada. Lo que cambió fue que pasé a trabajar puramente en el CLI, aceleré y me centré en el desarrollo agéntico. Dos o tres meses después empecé a decir «asume que la IA y yo somos uno», y quité de GitHub el trailer de Claude Code. Igual que cuando mando un email no pongo «enviado desde mi iPhone».

La respuesta típica es que el iPhone no escribe el correo y Claude Code sí escribe el código. Yo creo que el iPhone sí escribe el correo. Lo envía, se conecta a la red, tiene la batería que permite que la pantalla se encienda. El iPhone es el 90 % de lo que necesitas para enviar ese correo.

## Mi 10 %

¿Y cuál es mi 10 % con Claude Code? Cada día menos, porque cada día se puede delegar más. Pero marco mi línea editorial, la dirección que quiero seguir y, sobre todo, firmo con la responsabilidad. Si se cae producción y lo arregla Claude Code sin intervención humana, dejaría que firmara él. Firmo yo porque soy el que se va a comer el marrón.

En Taxilane, mi proyecto personal, que es público, se ve muy claro. Tengo un agente principal en bucle que sigue el flujo de desarrollo de software seguro. Primero analiza el roadmap, el código y qué sacamos en la última release y cuándo. Luego planifica: a lo mejor no conviene meter mucho cambio de golpe y es mejor sacar una versión pequeña con fixes y después una gran funcionalidad. Pasa por diseño, donde casi todo se resuelve con estándares y buenas prácticas, y solo intervengo yo cuando no hay estándar, cuando las dos opciones son buenas o cuando no hay consenso. Después lanza subagentes para implementar todo lo que no se pise, porque una de las últimas capacidades de Taxilane es evaluar cuánto solapamiento van a tener dos agentes. Terminan, yo mergeo las pull requests y sigue. Es una sesión principal en bucle preguntándose «¿y ahora qué?» y subagentes haciendo el trabajo individual.

El roadmap está publicado, y en el 90 % he participado yo; el otro 10 % son sugerencias de Fable 5.2 que he aceptado: huecos, mejoras o funcionalidades. Los que implementan son Opus 5.5.

¿Me leo las pull requests línea a línea? En este proyecto, ni las miro. Veo el título, la descripción y qué cambio se ha hecho, muy a alto nivel, y le doy al botón de mergear. No lo tengo automatizado precisamente porque eso sí lo quiero ver. El código no lo leo porque los implementadores ya lo hacen muy bien. A veces se desvían, y entonces lo que hay que hacer es trabajar en las guidelines y los guardarraíles.

Entonces, ¿qué significa mi firma si no he leído el código? Que yo he diseñado el sistema que lo revisa, que al final es lo mismo.

En el trabajo, con una app móvil y usuarios reales, el sistema de revisión es mucho más sofisticado. No reviso solo yo con mis agentes: también revisan los agentes de mi manager y de mi tech lead, cada uno con sus configuraciones y filtros personales. La lectura está delegada en los agentes y el humano aporta el criterio.

## Lo que he roto por el camino

Que delegue tanto no quiere decir que no se me cuele nada. Se me ha colado muchas veces, más en mi entorno personal, que uso como laboratorio, que en el trabajo, donde lo he pillado todo en revisión de código o, últimamente, con hooks y agentes que revisan.

En el laboratorio me he cargado dos instalaciones de Linux del servidor. En una estaba trasteando, montando un servidor, no recuerdo si de Jellyfin o de algún juego sin online. El agente tenía permisos de escritura y se puso a tirar comandos como loco, corrompió alguna carpeta del Ubuntu Server y fue imposible que arrancara. Me di cuenta cuando se cayó.

A partir de ahí puse una frontera muy clara: lectura frente a escritura. El agente sigue teniendo su propia clave SSH en el servidor y lee lo que quiera, pero limitada a solo lectura, y los comandos de escritura los superviso yo. Y me estoy planteando virtualizar, para no tener que reinstalar desde copias físicas la próxima vez.

Con Taxilane ha habido bugs y metidas de gamba gordas. Y con este mismo blog hubo un rediseño en el que desaparecieron proyectos del portfolio.

## Cómo se hace este blog

Lo que de verdad quería contar es esto. Soy muy hablador y extrovertido, pero siempre me ha dado pereza contar qué hago y cómo fuera de mi círculo cercano. Mucha gente me ha dicho que debería contarlo, que son cosas chulas.

El proceso es el de este post. Primero, la llamada en moto con las ideas. Después, una entrevista por voz en la que el modelo me pregunta y yo contesto como hablo. Eso es lo que le da la parte humana: le doy los contenidos para que el post sea mío. Es mucho más fácil tener una conversación de un cuarto de hora que escribir a mano tus ideas, ordenarlas, revisarlas y editarlas.

De ahí se aterriza un documento y se lo paso a Claude Code, que tiene acceso al repositorio de la web y una skill con mi estilo. La skill ha analizado cosas que he escrito yo, como correos y conversaciones con el modelo, nada privado ni confidencial, y le da un filtro con mi forma de hablar y mis coletillas. Prepara el post, lo mete en el repositorio, hace commit y merge, sacamos la release y se publica.

A mano no retoco nada, pero me lo leo y le digo «esto cámbialo», «esto yo nunca lo diría» o «dilo así». Todas esas correcciones retroalimentan la skill.

El blog tiene la mente y las experiencias de un humano, pero una IA al volante que le ahorra tiempo: una o dos horas a la semana en lugar de diez veces más. La IA es solo el medio, no el fin.

¿Y al que me diga «vaya mierda de blog hecho con IA»? Que no ha leído el post. Si lo hubiera leído, entendería que la IA solo lo escribe y que lo que cuenta es mío. Es como decir «vaya comentario de mierda, que está escrito desde un ordenador».

## ¿Compensa?

Lo estoy echando a andar, así que aún no ha tenido impacto: muy pocas personas me han dicho que han leído algo y que está muy chulo. Lo que sí noto es que estos poderes de velocidad y agilidad en lo digital hacen que yo, que ya era un liado, esté haciendo muchas más cosas que antes ni me planteaba.

¿Me compensa o me desborda? Un poco de cada. Cuando me veo desbordado, entro en modo optimización y busco más cosas que automatizar para poder hacer aún más. Y un ejemplo de algo que antes ni me había planteado es este propio blog.
