# Kanade music-first UI Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans. Steps use checkbox syntax.

**Goal:** Make the Home feed faster to reach and the cinematic player easier to read.
**Architecture:** Adjust existing Compose hierarchy and pure sizing rules. Reuse the existing GlassPlayerControls and background capture. Do not change app chrome or playback.
**Tech Stack:** Kotlin, Compose, Liquid, JUnit, GitHub Actions
**Spec:** docs/superpowers/specs/2026-12-02-music-first-ui-design.md

## Tasks
- [x] Add and run sizing regressions for compact, typical and expanded heights.
- [x] Add bounded sizing helpers and update Home and Now Playing to use them. Keep the Home editor state and video preference.
- [x] Reuse glass transport wrapper, capture only background artwork/video, and preserve bottom glass chrome byte-for-byte.
- [ ] Render and inspect the two-screen design mockup, run focused tests and git diff checks, then open a draft for Android CI.
