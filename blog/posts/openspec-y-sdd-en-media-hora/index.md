---
title: "OpenSpec y SDD en media hora"
date: 2026-12-04
summary: "Qué es el spec-driven development, cómo se pone en marcha OpenSpec en un proyecto y cómo se hace un cambio completo, de la propuesta al archivo, siguiendo un cambio real y público que me llevó 32 minutos, 5 de ellos míos."
lang: es
translationKey: openspec-and-sdd-in-half-an-hour
tags: [ia, agentes, openspec]
---

*Publiqué este post cuando el proyecto aún se llamaba ShogunAi. Ahora es Taxilane, y he puesto al día los nombres y los comandos.*

El 4 de diciembre hice un cambio en Taxilane, uno de mis proyectos personales, y lo fui contando en voz alta mientras ocurría para poder escribir este post. Desde que lo lancé hasta que la pull request estuvo abierta pasaron 32 minutos, y de esos 32 diría que míos fueron 5: lo que tardé en leer el plan y decidir un par de cosas. El resto del rato trabajó el agente y yo estuve a otra cosa.

Ese cambio lo planifiqué con OpenSpec, como prácticamente todo lo que hago. Así que vamos con eso: qué es, cómo se pone en marcha en un proyecto y cómo se hace un cambio completo. La idea de este post, más que contar una historieta personal, es que cuando lo cierres tengas OpenSpec inicializado y hayas hecho tu primer cambio, sin dar nada por sabido.

## Qué es y para qué sirve

SDD son las siglas de spec-driven development, que viene a ser escribir qué se va a hacer antes de hacerlo. Si has usado el modo plan de un agente, es la misma idea. Yo lo explicaría como el papel y boli de toda la vida, ponerte a dibujar lo que quieres programar antes de programarlo.

[OpenSpec](https://github.com/Fission-AI/OpenSpec) es una herramienta gratuita y de código abierto que le pone un método cerrado a eso. Su documentación lo cuenta como una capa ligera de especificación para acordar qué se construye antes de escribir código. Para mí no es más que un framework de comunicación con mis agentes, un estándar de «oye, chicos, hay que planificar así».

A mí no me aportó una metodología revolucionaria, porque ya planificaba antes de programar. Lo que sí me aportó es el marco: poder recordar por qué tomé ciertas decisiones y vigilar qué decisiones toma el agente. Es burocracia, pero no me importa, porque quien la escribe y la tiene que seguir es el agente. Yo leo.

Un ejemplo. En verano, cuando empecé a meter los worktrees en Taxilane, que son copias de las carpetas en las que trabajas para que los agentes no choquen entre ellos, el agente decidió por su cuenta que los de los cambios terminados no se borraban. Se me llenaba el disco de mierda. Cuando volví a la decisión para entender por qué se había hecho así, me encontré con que estaba escrita y con que yo no me la había leído. Levantar el pie del cuello al agente antes de hora, sin tener cerradas las protecciones, es un buen aprendizaje, y sin ese registro no habría sabido ni dónde mirar.

## Lo que necesitas antes de empezar

Tres cosas, y las tres valen para cualquier lenguaje.

Lo primero, un proyecto en git. Git es el programa que guarda el historial de un proyecto. Cada guardado se llama commit, y un diff es lo que hemos modificado desde el último guardado. No hace falta saber más para seguir este post.

Lo segundo, un agente de programación. Yo uso Claude Code, pero OpenSpec funciona con más de 30 herramientas distintas.

Y por último, una terminal, que es la ventana donde se escriben comandos.

## Instalar e inicializar

En macOS o Linux se instala con una línea en la terminal:

```bash
curl -fsSL https://openspec.dev/cli/install.sh | sh
```

Si prefieres un gestor de paquetes, también está en Homebrew (`brew install openspec`) y en npm (`npm install -g @fission-ai/openspec@latest`). En Windows la línea es otra y está en su documentación.

Después entras en la carpeta de tu proyecto y lo inicializas:

```bash
cd tu-proyecto
openspec init
```

Te pregunta qué agente usas y crea dos cosas. La primera es una carpeta `openspec/` con un fichero de configuración y dos carpetas dentro, `specs/` y `changes/`, que al principio están vacías. La segunda son unas skills para tu agente. Una skill es un conjunto de instrucciones que permiten al agente realizar una acción, y las que vas a usar son tres: `/openspec-propose` para planificar un cambio, `/openspec-apply-change` para implementarlo y `/openspec-archive-change` para cerrarlo. Si ves en mis repositorios `/opsx:propose` y compañía, son los nombres que tenían en la versión 1.

Haz un commit con lo que ha creado y ya está, no hay más instalación.

## Los cuatro ficheros de un cambio

Cada cambio vive en su propia carpeta, dentro de `openspec/changes/`, y tiene cuatro ficheros. Los escribe el agente y tú los lees.

![Los cuatro ficheros de un cambio y la pregunta a la que responde cada uno](artefactos.svg)

La propuesta es la traducción de lo que tú le has pedido al agente, para ver si realmente ha entendido lo que quieres. El diseño es cómo va a resolver esa propuesta: con qué tecnologías, qué decisiones toma, cómo va a hacerlo. La spec son las condiciones y resultados esperados que siempre deben cumplirse, del tipo «siempre que el usuario pulse en crear un nuevo worktree, se debe crear un nuevo worktree». Y la lista de tareas son los cambios o acciones necesarios para llegar al objetivo del diseño y cumplir la spec.

## El recorrido

Todos los cambios siguen el mismo camino, y lo importante es fijarse en quién hace cada paso.

![Recorrido de un cambio en seis pasos, alternando entre la persona y el agente](recorrido.svg)

Tú pides el cambio, el agente propone, tú lees y decides hasta que acabas con un plan que te convence, el agente implementa mientras tú te vas a hacer otras cosas, tú revisas y validas, y por último se archiva y se abre la pull request.

## Un cambio real, de principio a fin

Vamos con el del 4 de diciembre. Lo único que hay que saber de Taxilane para seguirlo es que tiene tres piezas: el core, que es donde vive la lógica, el CLI, que es un programa que corre en terminal, y la app de escritorio. El cambio era pequeño. Al crear worktrees de varios repositorios a la vez, la app de escritorio ya avisaba de qué carpetas necesitaban `pod install`, que es un comando que instala dependencias en iOS, y el CLI no decía nada.

Lo elegí entre tres candidatos del roadmap. Uno de los descartados era dar más espacio a un texto en una pantalla, y la razón para descartarlo me parece útil para el que empieza: es mínimo, pero es interfaz, hay que comprobarlo a ojo y OpenSpec luce poco en un cambio así. Para aprender viene mejor uno con un porqué real, una decisión de diseño y un resultado que se pueda comprobar.

### Pedir el cambio

Yo tengo esto muy automatizado y el mensaje lo escribe un agente principal, pero lo que le llegó al agente que planifica tenía tres partes, y son las que tendrías que escribir tú: qué quiero, dónde mirar y dónde parar. A mano sería algo así:

```text
/openspec-propose Quiero que taxilane new, al crear un grupo multirepo,
nombre las carpetas que todavía necesitan pod install, como ya hace
el diálogo de la app de escritorio.

Mira cómo lo resuelve el diálogo antes de proponer nada.

Cuando tengas el plan, haz commit y párate: no implementes hasta
que te dé el visto bueno.
```

El commit del plan no es un capricho. Sirve para que, cuando el plan cambie al discutirlo con el agente, el diff enseñe claro qué ha tocado.

### Leer el plan

El agente volvió con los cuatro ficheros y un resumen. La propuesta empezaba por el porqué:

```markdown
## Why

The desktop app's multirepo "New change" dialog names those
folders, but `taxilane new` creating a multirepo group prints
nothing about them. An agent creating a group from the command
line gets an iOS worktree that can't build and isn't told why.
```

En mi proyecto los ficheros de OpenSpec se escriben en inglés, igual que el código. En el tuyo pueden ir en el idioma que quieras. Los trozos que pego aquí están recortados, los ficheros enteros están en el repositorio.

¿Qué leo yo? Depende de la importancia del cambio y de las consecuencias de equivocarse. En uno como este leo el resumen que me da el agente y, del diseño, las decisiones que ha tomado. Y ahí estaba la que no me valía. El plan decía que el cambio era solo del CLI y que el CLI iba a nombrar más carpetas que la app de escritorio, es decir, que las dos piezas iban a contar cosas distintas de lo mismo.

Le contesté con una frase: el CLI y el escritorio no se deben desalinear.

### Decidir

El agente rehízo el plan. Propuso que la regla de qué se avisa viviera en un solo sitio, en el core, y que el CLI y la app de escritorio la leyeran de ahí, y me preguntó hasta dónde aplicarla. Elegí la opción amplia, porque mantiene la alineación de las dos piezas aunque amplíe un poquito el alcance. El cambio que había elegido por pequeño creció en cuanto leí el plan con atención, y me parece bien que crezca ahí, en el papel, y no cuando ya está programado.

Así quedó la decisión en el diseño, con las alternativas que se descartaron:

```markdown
### The notice is a value in core, derived from `PodsPreparation`

Alternatives considered:

- Keep each side's selection and add a test that compares them.
  Rejected: `cli` and `desktopApp` don't depend on each other,
  so the test would have to duplicate both selections, which is
  the drift it is meant to catch.
```

Y así se lee un escenario de la spec, que es lo que después se convierte en un test:

```markdown
#### Scenario: Pods that couldn't be prepared
- **WHEN** `taxilane new TASK-12` couldn't prepare the pods
  with the error `git failed`
- **THEN** standard error has the line
  `taxilane: couldn't prepare the pods: git failed`
```

Esta segunda vuelta la miré muy por encima, viendo el diff mientras el agente lo escribía. Un Opus 5.5 ya da un resultado bastante bueno y me fío bastante del resumen. Al que empieza, que su nivel de confianza es mucho más bajo que el mío, le diría que lea el diff entero.

### Implementar

Para un cambio pequeño como este, en el que si hay un error se corrige rápido, con eso ya le di el visto bueno:

```text
/openspec-apply-change
```

Lo que hace es disparar al agente para que vaya una por una por las tareas, que aquí eran 10, marcando cada casilla cuando la termina:

```markdown
## 4. Group output

- [x] 4.1 In `newGroup`, print `podsLines(result.pods)` for each
      created repository on standard error
- [x] 4.2 Add `pods` with `podsJson(result.pods)` to each entry
      of `repos` in `groupCreationJson`
```

Y yo me fui a otra cosa. Cuando terminó, me avisó.

### Revisar

El agente volvió con un informe: las 10 tareas hechas, un test por cada escenario de la spec y la documentación actualizada. También me contó que había corregido dos tareas porque un nombre había cambiado durante la implementación. No veo problema mientras me lo diga y sea consecuente, que para eso está el diff.

En este cambio probó el agente. En uno con más consecuencias pruebo yo. Y si estás empezando, aquí va el segundo commit que te recomiendo, antes de ponerte a revisar, para ver después si un «súbeme esto un píxel» lo ha resuelto con bisturí o reescribiendo el fichero entero.

### Archivar y abrir la pull request

Lo último es cerrar el cambio:

```text
/openspec-archive-change
```

Al archivar pasan dos cosas. La carpeta del cambio se mueve a `openspec/changes/archive/` con la fecha delante, y ahí se queda como registro de por qué se hizo así. Y la spec del cambio, que solo traía las diferencias, se integra en las specs del proyecto, en `openspec/specs/`, que pasan a describir cómo funciona ahora. El siguiente cambio parte de ahí.

Yo archivo antes de abrir la pull request. La verdad es que nunca me lo había planteado, es una cuestión de comodidad: si archivara después se me quedarían cambios sueltos que seguir revisando, y así mi trabajo termina cuando entrego la pull request. Si en la revisión piden algo, se cambia sobre lo archivado.

La pull request pasó sus cuatro checks, los tests en Linux, Windows y macOS y la documentación. La ojeé como leería la de un compañero, sin discutirle el código, y la mergeé.

## Las cuentas

El git es público, lo puedes validar. El commit del plan es de las 20:46, el del plan corregido de las 20:53 y la [pull request](https://github.com/CiroFeliu/Taxilane/pull/331) se abrió a las 21:13, con 26 ficheros tocados, 500 líneas añadidas y 34 quitadas. El [cambio archivado](https://github.com/CiroFeliu/Taxilane/tree/develop/openspec/changes/archive/2026-12-04-multirepo-pods-output) está en el repositorio con sus cuatro ficheros, junto a otros 211.

Esos 32 minutos son con mi configuración, que lleva meses afinándose. No sé cuánto tarda alguien que lo inicializa por primera vez, y no voy a prometer que sea media hora de reloj. Lo que sí sé es que mi parte fueron tres decisiones: que las dos piezas no se desalinearan, hasta dónde aplicarlo y el visto bueno.

## Para tu primer cambio

Elige algo pequeño que tenga un resultado que se pueda comprobar, y no un retoque visual. Escribe las tres partes del mensaje, qué quieres, dónde mirar y dónde parar. Lee la propuesta antes que nada y no des el visto bueno hasta que cuente lo mismo que tú tenías en la cabeza.

Yo ahora mismo no hago prácticamente ningún cambio sin OpenSpec, y cuando tengo varias cosas pequeñas las junto en uno.

¿Es la mejor herramienta para esto? No lo sé. Lo que sé es que el valor que aporta es superior a toda la paja y la burocracia que crea. Sin OpenSpec habría detectado igual que el plan desalineaba el CLI y el escritorio, pero no habría quedado registrado.
