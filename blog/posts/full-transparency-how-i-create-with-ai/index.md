---
title: "Full transparency: how I create with AI"
date: 2026-11-29
summary: "This post was born in a voice call with Claude while I was riding my motorbike. I explain how I create with AI on the blog and in my personal projects, what I delegate, what I've broken along the way and why I'm the one who signs."
lang: en
translationKey: transparency-how-i-create-with-ai
tags: [ai, agents, blog]
---

*I published this post when the project was still called ShogunAi. It's Taxilane now, and I've updated the name.*

This post started on a motorbike. I get around and travel by motorbike with a Cardo intercom, and on one of those trips I opened a voice call with Claude and told it three ideas. This was one of them. We discussed it for a while: whether it was a good idea, whether it made sense, whether the LinkedIn community would jump down my throat for automating a blog and tell me "what a crap blog, made with AI". In the end I asked it to leave it as a draft in my email, because I didn't have my hands free.

So let's go with full transparency: how I create with AI, on the blog and in my personal projects, which part I bring and which part the machine brings.

## Assume the AI and I are one

There wasn't a specific moment, it's been an evolution. Around 2023 I started working closely with what was around back then, ChatGPT and the like. When I landed in my current job, in February 2025, I already came in with plenty of AI tools of my own: Cursor and everything within my reach.

The turning point came in February 2026, when my bosses signed me up for an AI training. I already knew many of the concepts, but not in such a deep and structured way. What changed was that I moved to working purely in the CLI, sped up and focused on agentic development. Two or three months later I started saying "assume the AI and I are one", and I removed the Claude Code trailer from GitHub. Just like when I send an email I don't add "sent from my iPhone".

The typical answer is that the iPhone doesn't write the email and Claude Code does write the code. I think the iPhone does write the email. It sends it, it connects to the network, it has the battery that lets the screen turn on. The iPhone is 90% of what you need to send that email.

## My 10%

And what's my 10% with Claude Code? Less every day, because every day more can be delegated. But I set my editorial line, the direction I want to follow and, above all, I sign with the responsibility. If production goes down and Claude Code fixes it with no human involved, I'd let it sign. I sign because I'm the one who's going to take the heat.

In Taxilane, my personal project, which is public, you can see it very clearly. I have a main agent in a loop that follows the secure software development flow. First it analyses the roadmap, the code and what we shipped in the last release and when. Then it plans: maybe it's better not to put in a lot of changes at once, and to ship a small version with fixes first and a big feature after. It goes through design, where almost everything is solved with standards and good practices, and I only step in when there's no standard, when both options are good or when there's no consensus. Then it launches subagents to implement everything that won't overlap, because one of Taxilane's latest capabilities is estimating how much two agents are going to overlap. They finish, I merge the pull requests and it carries on. It's a main session in a loop asking itself "and now what?" and subagents doing the individual work.

The roadmap is published, and I've taken part in 90% of it; the other 10% are suggestions from Fable 5.2 that I accepted: gaps, improvements or features. The ones implementing are Opus 5.5.

Do I read the pull requests line by line? In this project, I don't even look at them. I see the title, the description and what change was made, at a very high level, and I hit the merge button. I haven't automated that precisely because that's the part I do want to see. I don't read the code because the implementers already do it very well. Sometimes they drift, and then what you have to do is work on the guidelines and the guardrails.

So what does my signature mean if I haven't read the code? That I designed the system that reviews it, which in the end is the same thing.

At work, with a mobile app and real users, the review system is much more sophisticated. It's not just me reviewing with my agents: my manager's and my tech lead's agents review too, each with their own configurations and personal filters. The reading is delegated to the agents and the human brings the judgement.

## What I've broken along the way

Delegating this much doesn't mean nothing slips through. Plenty has slipped through, more in my personal environment, which I use as a lab, than at work, where I've caught everything in code review or, lately, with hooks and reviewing agents.

In the lab I've wrecked two Linux installs on the server. In one I was tinkering, setting up a server, I don't remember if it was Jellyfin or some game without online play. The agent had write permissions and started firing off commands like crazy, corrupted some folder of the Ubuntu Server and there was no way to boot it. I noticed when it went down.

From then on I drew a very clear line: read versus write. The agent still has its own SSH key on the server and reads whatever it wants, but limited to read-only, and I supervise the write commands. And I'm thinking about virtualising, so I don't have to reinstall from physical backups next time.

With Taxilane there have been bugs and some big blunders. And with this very blog there was a redesign in which projects disappeared from the portfolio.

## How this blog is made

This is what I really wanted to tell. I'm very chatty and outgoing, but I've always been too lazy to tell what I do and how outside my close circle. A lot of people have told me I should talk about it, that it's cool stuff.

The process is the one behind this post. First, the motorbike call with the ideas. Then a voice interview where the model asks me questions and I answer the way I talk. That's what gives it the human part: I give it the content so the post is mine. It's much easier to have a quarter-of-an-hour conversation than to write your ideas by hand, order them, review them and edit them.

From there it lands in a document and I pass it to Claude Code, which has access to the website's repository and a skill with my style. The skill has analysed things I've written, like emails and conversations with the model, nothing private or confidential, and gives it a filter with my way of talking and my pet phrases. It prepares the post, puts it in the repository, commits and merges, we ship the release and it's published.

I don't touch anything by hand, but I read it and tell it "change this", "I'd never say this" or "say it like this". All those corrections feed back into the skill.

The blog has the mind and the experiences of a human, but an AI at the wheel that saves it time: one or two hours a week instead of ten times that. AI is just the means, not the end.

And to whoever tells me "what a crap blog, made with AI"? That they haven't read the post. If they had, they'd understand that the AI only writes it and that what it tells is mine. It's like saying "what a crap comment, it was written on a computer".

## Is it worth it?

I'm just getting it off the ground, so it hasn't had an impact yet: very few people have told me they've read something and that it's really cool. What I do notice is that these powers of speed and agility in the digital world mean that I, who was already always juggling things, am doing many more things that I wouldn't even have considered before.

Is it worth it or does it overwhelm me? A bit of both. When I feel overwhelmed, I go into optimisation mode and look for more things to automate so I can do even more. And one example of something I'd never even considered before is this very blog.
