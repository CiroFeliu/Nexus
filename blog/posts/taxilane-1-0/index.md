---
title: "ShogunAi is now Taxilane, and 1.0 is out"
date: 2026-12-06
summary: "The tool that lets several agents work at the same time on the same machine without stepping on each other has a new name and reaches 1.0. What changed since October, who uses it and why I can't wait any longer to show it."
lang: en
translationKey: taxilane-1-0
tags: [taxilane, agents, worktrees]
---

In October I wrote here about how I built ShogunAi so several agents could work at the same time on the same project without fighting over ports, the database or the emulator. From today it's called Taxilane, and the new name comes with version 1.0.

I didn't care much about the name, to be honest, because I didn't think the project would grow this much. But when I was about to publish it under my own name, I saw that searching for ShogunAi brought up other products first, one of them also an AI tool and another one about parallel agents, so it had to change. Taxilane made me laugh and it makes total sense: it's the lane planes take to reach the runway, and what the tool does is a lot like the control tower's job, making sure everyone has their spot and waits their turn so nobody collides. In fact, the desktop app was already called the control tower before the change.

## What Taxilane is

A Git worktree isolates an agent's code, but an agent needs more than code to work: the local files the build expects, its own ports, its own emulator or simulator, and build daemons and caches that don't collide with its neighbour's. Taxilane gives every worktree that whole environment, ready the moment the agent starts, and takes it down when the worktree is removed.

It doesn't run agents or replace your tool: it works through the hooks of the ones you already use, like Claude Code, Codex, Cursor or Herdr, or from a script. And the desktop app shows you at a glance, across all your projects, which agent is working where, which one is waiting for your answer and which one is done.

![Three Claude Code agents on the same machine, first without Taxilane and then with it: each with its own emulator, simulator, ports and Compose project, and the control tower showing each one's state](demo.mp4)

## What changed since October

Seven versions have come out since the first post, from 0.9.4 to 1.0. The Android CLI integration has been a before and after, but honestly my agents use almost everything I've added: physical phones lent to agents, the notice when an agent is done or waiting for you, build turns so the machine doesn't choke. The only thing I don't use is Orca, which I added for a friend.

Why 1.0 now and not 0.15 has a very simple answer: because it's the launch.

## Why I can't wait any longer

I had everything ready by the end of October, with the post and the video published, and the plan was to share it as soon as Hacker News let me submit it from a new account. Between that and being very busy at work, more than a month went by, and honestly it stressed me out.

When I started, in July, I looked for a tool that did this and didn't find one. Now, looking harder, there are several that tackle parts of the same problem: [workz](https://github.com/rohansx/workz) and [worktree-compose](https://github.com/mostafasudo/worktree-compose) hand out ports and Docker Compose stacks per worktree, [Splashdown](https://github.com/nielsmadan/splashdown) does the same with simulators and emulators, [agentlane](https://github.com/north-star-hq/agentlane) brings together ports, databases and devices, and [agent-device](https://github.com/callstack/agent-device), by Callstack, makes sure two agents don't grab the same simulator. So many people having the same problem tells me I wasn't crazy, and also that I can't keep waiting for the perfect moment.

## Who uses it

As far as I know, four or five coworkers, two friends, my brother and my partner. The moment I keep is a recent one: I was teaching a coworker to parallelize with agents, they ran into a problem and asked me if there was a fix. I told them yes, install this. They asked who made it, and I told them I did.

## How to try it

On macOS, with Homebrew:

```bash
brew tap CiroFeliu/taxilane
brew trust --tap CiroFeliu/taxilane
brew install --cask taxilane
```

On Windows with Scoop (`scoop bucket add taxilane https://github.com/CiroFeliu/scoop-taxilane` and `scoop install taxilane`), and on Linux with the `.deb` from the [latest release](https://github.com/CiroFeliu/Taxilane/releases/latest). If you want to see for yourself what's in the video, the demo with its three tasks is in [taxilane-demo](https://github.com/CiroFeliu/taxilane-demo), and the docs are at [taxilane.dev](https://taxilane.dev).

It's open source and on [GitHub](https://github.com/CiroFeliu/Taxilane). If you work with several agents at once, take a look, leave it a star if you find it useful and try it on your project. And if something collides in your stack, [open an issue](https://github.com/CiroFeliu/Taxilane/issues) and we'll look at it.
