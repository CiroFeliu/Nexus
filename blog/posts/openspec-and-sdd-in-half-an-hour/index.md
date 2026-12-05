---
title: "OpenSpec and SDD in half an hour"
date: 2026-12-04
summary: "What spec-driven development is, how to set up OpenSpec in a project and how to make a full change, from the proposal to the archive, following a real, public change that took me 32 minutes, 5 of them mine."
lang: en
translationKey: openspec-and-sdd-in-half-an-hour
tags: [ai, agents, openspec]
---

*I published this post when the project was still called ShogunAi. It's Taxilane now, and I've updated the names and commands.*

On December 4th I made a change in Taxilane, one of my personal projects, and I talked through it out loud while it happened so I could write this post. From the moment I launched it until the pull request was open, 32 minutes went by, and of those 32 I'd say 5 were mine: the time it took me to read the plan and decide a couple of things. The rest of the time the agent worked and I was doing something else.

I planned that change with OpenSpec, like practically everything I do. So let's go with that: what it is, how to set it up in a project and how to make a full change. The idea of this post, more than telling a personal story, is that when you close it you have OpenSpec initialized and you've made your first change, without assuming you know anything beforehand.

## What it is and what it's for

SDD stands for spec-driven development, which comes down to writing what is going to be done before doing it. If you've used an agent's plan mode, it's the same idea. I'd explain it as good old pen and paper, sitting down to draw what you want to code before coding it.

[OpenSpec](https://github.com/Fission-AI/OpenSpec) is a free, open source tool that gives that a closed method. Its documentation describes it as a lightweight spec layer to agree on what to build before any code is written. To me it's nothing more than a framework to communicate with my agents, a standard of "hey, guys, this is how we plan".

It didn't bring me a revolutionary methodology, because I already planned before coding. What it did bring me is the frame: being able to remember why I made certain decisions and to keep an eye on the decisions the agent makes. It's bureaucracy, but I don't mind, because the one who writes it and has to follow it is the agent. I read.

An example. In summer, when I started adding worktrees to Taxilane, which are copies of the folders you work in so that agents don't crash into each other, the agent decided on its own that the ones of finished changes weren't deleted. My disk kept filling up with crap. When I went back to the decision to understand why it had been done that way, I found that it was written down and that I hadn't read it. Taking your foot off the agent's neck too early, without having the protections in place, is a good lesson, and without that record I wouldn't even have known where to look.

## What you need before you start

Three things, and all three work for any language.

First, a project in git. Git is the program that keeps a project's history. Each save is called a commit, and a diff is what we've changed since the last save. You don't need to know more to follow this post.

Second, a coding agent. I use Claude Code, but OpenSpec works with more than 30 different tools.

And last, a terminal, which is the window where you type commands.

## Install and initialize

On macOS or Linux you install it with one line in the terminal:

```bash
curl -fsSL https://openspec.dev/cli/install.sh | sh
```

If you prefer a package manager, it's also on Homebrew (`brew install openspec`) and on npm (`npm install -g @fission-ai/openspec@latest`). On Windows the line is different and it's in their documentation.

Then you go into your project's folder and initialize it:

```bash
cd your-project
openspec init
```

It asks which agent you use and creates two things. The first is an `openspec/` folder with a configuration file and two folders inside, `specs/` and `changes/`, which start out empty. The second is a few skills for your agent. A skill is a set of instructions that lets the agent perform an action, and you're going to use three of them: `/openspec-propose` to plan a change, `/openspec-apply-change` to implement it and `/openspec-archive-change` to close it. If you see `/opsx:propose` and friends in my repositories, those are the names they had in version 1.

Make a commit with what it created and that's it, there's no more setup.

## The four files of a change

Each change lives in its own folder, inside `openspec/changes/`, and has four files. The agent writes them and you read them.

![The four files of a change and the question each one answers](artifacts.svg)

The proposal is the translation of what you asked the agent for, to see whether it really understood what you want. The design is how it's going to solve that proposal: with which technologies, which decisions it makes, how it's going to do it. The spec is the conditions and expected results that must always hold, things like "whenever the user clicks on create a new worktree, a new worktree must be created". And the task list is the changes or actions needed to reach the design's goal and meet the spec.

## The path

Every change follows the same path, and the important part is to notice who does each step.

![The path of a change in six steps, alternating between the person and the agent](path.svg)

You ask for the change, the agent proposes, you read and decide until you end up with a plan that convinces you, the agent implements while you go do other things, you review and validate, and finally the change is archived and the pull request is opened.

## A real change, start to finish

Let's go with the one from December 4th. The only thing you need to know about Taxilane to follow it is that it has three pieces: the core, which is where the logic lives, the CLI, which is a program that runs in the terminal, and the desktop app. The change was small. When creating worktrees for several repositories at once, the desktop app already told you which folders needed `pod install`, which is a command that installs dependencies on iOS, and the CLI said nothing.

I picked it from three candidates on the roadmap. One of the discarded ones was giving more room to a text on a screen, and the reason to discard it seems useful to me for someone starting out: it's tiny, but it's interface, you have to check it by eye and OpenSpec doesn't shine much on a change like that. To learn, it's better to take one with a real why, a design decision and a result you can check.

### Asking for the change

I have this very automated and the message is written by a main agent, but what reached the agent that plans had three parts, and they're the ones you'd have to write yourself: what I want, where to look and where to stop. By hand it would be something like this:

```text
/openspec-propose I want taxilane new, when it creates a multirepo
group, to name the folders that still need pod install, as the
desktop app's dialog already does.

Look at how the dialog solves it before proposing anything.

When you have the plan, commit it and stop: don't implement until
I give you the go-ahead.
```

Committing the plan isn't a whim. It's so that, when the plan changes while you discuss it with the agent, the diff clearly shows what it touched.

### Reading the plan

The agent came back with the four files and a summary. The proposal started with the why:

```markdown
## Why

The desktop app's multirepo "New change" dialog names those
folders, but `taxilane new` creating a multirepo group prints
nothing about them. An agent creating a group from the command
line gets an iOS worktree that can't build and isn't told why.
```

In my project the OpenSpec files are written in English, like the code. In yours they can be in whatever language you want. The pieces I paste here are trimmed, the full files are in the repository.

What do I read? It depends on how important the change is and on the consequences of getting it wrong. In one like this I read the summary the agent gives me and, from the design, the decisions it made. And that's where the one I didn't accept was. The plan said the change was only in the CLI and that the CLI was going to name more folders than the desktop app, that is, the two pieces were going to say different things about the same thing.

I answered with one sentence: the CLI and the desktop app must not drift apart.

### Deciding

The agent redid the plan. It proposed that the rule about what gets reported live in a single place, in the core, and that the CLI and the desktop app read it from there, and it asked me how far to apply it. I chose the wide option, because it keeps the two pieces aligned even if it widens the scope a little. The change I had picked for being small grew as soon as I read the plan carefully, and I'm fine with it growing there, on paper, and not when it's already coded.

This is how the decision ended up in the design, with the alternatives that were rejected:

```markdown
### The notice is a value in core, derived from `PodsPreparation`

Alternatives considered:

- Keep each side's selection and add a test that compares them.
  Rejected: `cli` and `desktopApp` don't depend on each other,
  so the test would have to duplicate both selections, which is
  the drift it is meant to catch.
```

And this is how a scenario of the spec reads, which is what later becomes a test:

```markdown
#### Scenario: Pods that couldn't be prepared
- **WHEN** `taxilane new TASK-12` couldn't prepare the pods
  with the error `git failed`
- **THEN** standard error has the line
  `taxilane: couldn't prepare the pods: git failed`
```

This second round I only skimmed, watching the diff while the agent wrote it. An Opus 5.5 already gives a pretty good result and I trust the summary quite a lot. To someone starting out, whose level of trust is much lower than mine, I'd say read the whole diff.

### Implementing

For a small change like this one, where a mistake is quick to fix, that was enough for me to give the go-ahead:

```text
/openspec-apply-change
```

What it does is set the agent off to go through the tasks one by one, 10 of them here, ticking each box when it finishes:

```markdown
## 4. Group output

- [x] 4.1 In `newGroup`, print `podsLines(result.pods)` for each
      created repository on standard error
- [x] 4.2 Add `pods` with `podsJson(result.pods)` to each entry
      of `repos` in `groupCreationJson`
```

And I went to do something else. When it finished, it let me know.

### Reviewing

The agent came back with a report: the 10 tasks done, a test for each scenario of the spec and the documentation updated. It also told me it had corrected two tasks because a name had changed during the implementation. I don't see a problem as long as it tells me and it's consistent, that's what the diff is for.

In this change the agent did the testing. In one with more consequences I test it myself. And if you're starting out, this is where the second commit I recommend goes, before you start reviewing, so you can later see whether a "move this up one pixel" was solved with a scalpel or by rewriting the whole file.

### Archiving and opening the pull request

The last thing is to close the change:

```text
/openspec-archive-change
```

Two things happen on archive. The change's folder moves to `openspec/changes/archive/` with the date in front, and it stays there as a record of why it was done that way. And the change's spec, which only carried the differences, is merged into the project's specs, in `openspec/specs/`, which now describe how it works today. The next change starts from there.

I archive before opening the pull request. Honestly, I had never thought about it, it's a matter of comfort: if I archived afterwards I'd be left with loose changes to keep reviewing, and this way my work ends when I hand in the pull request. If the review asks for something, it's changed on top of what's archived.

The pull request passed its four checks, the tests on Linux, Windows and macOS and the documentation. I skimmed it the way I'd read a teammate's, without arguing over the code, and merged it.

## The numbers

The git history is public, you can verify it. The plan's commit is from 20:46, the corrected plan's from 20:53 and the [pull request](https://github.com/CiroFeliu/Taxilane/pull/331) was opened at 21:13, with 26 files touched, 500 lines added and 34 removed. The [archived change](https://github.com/CiroFeliu/Taxilane/tree/develop/openspec/changes/archive/2026-12-04-multirepo-pods-output) is in the repository with its four files, next to 211 others.

Those 32 minutes are with my setup, which has been tuned for months. I don't know how long it takes someone who initializes it for the first time, and I'm not going to promise it's half an hour on the clock. What I do know is that my part was three decisions: that the two pieces didn't drift apart, how far to apply it and the go-ahead.

## For your first change

Pick something small with a result you can check, and not a visual tweak. Write the three parts of the message, what you want, where to look and where to stop. Read the proposal before anything else and don't give the go-ahead until it says the same thing you had in your head.

Right now I make practically no change without OpenSpec, and when I have several small things I put them together in one.

Is it the best tool for this? I don't know. What I know is that the value it brings is greater than all the fluff and bureaucracy it creates. Without OpenSpec I would have caught just the same that the plan made the CLI and the desktop app drift apart, but it wouldn't have been recorded.
