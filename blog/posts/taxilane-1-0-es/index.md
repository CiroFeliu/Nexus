---
title: "ShogunAi ahora se llama Taxilane, y sale la 1.0"
date: 2026-12-06
summary: "La herramienta con la que varios agentes trabajan a la vez en la misma máquina sin pisarse cambia de nombre y llega a la 1.0. Qué ha cambiado desde octubre, quién la usa y por qué no puedo esperar más para enseñarla."
lang: es
translationKey: taxilane-1-0
tags: [taxilane, agents, worktrees]
---

En octubre conté aquí cómo había montado ShogunAi para que varios agentes trabajasen a la vez en el mismo proyecto sin pelearse por los puertos, la base de datos o el emulador. Desde hoy se llama Taxilane, y con el cambio de nombre sale la versión 1.0.

Lo del nombre no me importaba mucho, la verdad, porque no pensaba que el proyecto fuese a crecer tanto. Pero al ir a publicarlo con mi nombre vi que al buscar ShogunAi salían antes otros productos, uno de ellos también de IA y otro de agentes en paralelo, así que tocaba cambiarlo. Taxilane me hizo gracia y tiene todo el sentido: es la calle de rodaje por la que los aviones van a la pista, y lo que hace la herramienta se parece mucho al trabajo de la torre de control, que cada uno tenga su sitio y espere su turno para que no choquen. De hecho, la app de escritorio ya se llamaba torre de control antes del cambio.

## Qué es Taxilane

Un worktree de Git aísla el código de un agente, pero un agente necesita más que código para trabajar: los ficheros locales que espera la build, sus propios puertos, su propio emulador o simulador, y daemons y cachés de build que no choquen con los del vecino. Taxilane le da a cada worktree todo ese entorno, listo en cuanto el agente arranca, y lo recoge cuando el worktree se borra.

No ejecuta agentes ni sustituye a tu herramienta: funciona a través de los hooks de las que ya usas, como Claude Code, Codex, Cursor o Herdr, o desde un script. Y la app de escritorio te enseña, de un vistazo y en todos tus proyectos, qué agente trabaja dónde, cuál está esperando a que le contestes y cuál ha terminado.

![Tres agentes de Claude Code en la misma máquina, primero sin Taxilane y luego con él: cada uno con su emulador, su simulador, sus puertos y su Compose, y la torre de control con el estado de cada uno](demo.mp4)

## Qué ha cambiado desde octubre

Desde el primer post han salido siete versiones, de la 0.9.4 a la 1.0. La integración con el CLI de Android ha sido un antes y un después, pero la verdad es que mis agentes usan casi todo lo que he ido metiendo: los móviles físicos prestados a los agentes, el aviso de cuándo un agente ha terminado o te está esperando, los turnos de build para que la máquina no se ahogue. Lo único que no uso es Orca, que lo metí para un amigo.

Por qué ahora la 1.0 y no una 0.15 tiene una respuesta muy simple: porque es el lanzamiento.

## Por qué no puedo esperar más

Lo tenía todo listo desde finales de octubre, con el post y el vídeo publicados, y la idea era moverlo en cuanto Hacker News me dejase enviarlo con una cuenta nueva. Entre eso y que he estado muy liado en el trabajo, ha pasado más de un mes, y la verdad es que me ha agobiado.

Cuando empecé, en julio, busqué una herramienta que hiciera esto y no la encontré. Ahora, buscando bien, hay varias que atacan partes del mismo problema: [workz](https://github.com/rohansx/workz) y [worktree-compose](https://github.com/mostafasudo/worktree-compose) reparten puertos y stacks de Docker Compose por worktree, [Splashdown](https://github.com/nielsmadan/splashdown) hace lo mismo con simuladores y emuladores, [agentlane](https://github.com/north-star-hq/agentlane) junta puertos, bases de datos y dispositivos, y [agent-device](https://github.com/callstack/agent-device), de Callstack, se ocupa de que dos agentes no se quiten el mismo simulador. Que haya tanta gente con el mismo problema me dice que no estaba loco, y también que no puedo seguir esperando a tener el momento perfecto.

## Quién lo usa

Que yo sepa, cuatro o cinco compañeros de trabajo, dos amigos, mi hermano y mi pareja. El momento con el que me quedo es de hace poco: le estaba enseñando a un compañero a paralelizar con agentes, se encontró con un problema y me preguntó si tenía solución. Le dije que sí, que instalando esto. Me preguntó de quién era, y le conté que mío.

## Cómo probarlo

En macOS, con Homebrew:

```bash
brew tap CiroFeliu/taxilane
brew trust --tap CiroFeliu/taxilane
brew install --cask taxilane
```

En Windows con Scoop (`scoop bucket add taxilane https://github.com/CiroFeliu/scoop-taxilane` y `scoop install taxilane`), y en Linux con el `.deb` de la [última release](https://github.com/CiroFeliu/Taxilane/releases/latest). Si quieres ver con tus ojos lo que sale en el vídeo, la demo con sus tres tareas está en [taxilane-demo](https://github.com/CiroFeliu/taxilane-demo), y la documentación en [taxilane.dev](https://taxilane.dev).

Es open source y está en [GitHub](https://github.com/CiroFeliu/Taxilane). Si trabajas con varios agentes a la vez, échale un ojo, déjale una estrella si te parece útil y pruébalo con tu proyecto. Y si algo choca en tu stack, [abre un issue](https://github.com/CiroFeliu/Taxilane/issues) y lo miramos.
