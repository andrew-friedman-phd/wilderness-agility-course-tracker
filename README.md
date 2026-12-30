# Wilderness Agility Course Tracker

A RuneLite plugin for the OSRS Wilderness Agility Course - streak tracking, loot value, and a live guide to the next
obstacle in the lap.

## Features

- **Next-obstacle guide**: flashes an outline (plus a translucent fill) over whichever obstacle comes next in
  the lap - Dispenser, Obstacle Pipe, Ropeswing, Stepping Stone, Log Balance, then Climb Rocks - advancing only once
  that obstacle is actually confirmed (an Agility XP gain, or the dispenser's own chat response), not just on a
  click. If Climb Rocks doesn't produce a lap-completion message in time, the guide resets to the Obstacle Pipe
  rather than assuming the climb counted. The built-in RuneLite Agility plugin's own clickbox highlighting is
  suppressed while you're in this course specifically, so the two don't visually clash.
- **Streak tracking**: synced from the game's own "Your Wilderness Agility reward streak is: N" chat message on every
  completed lap, plus local handling in between laps - resets to 0 on leaving the course or dying, and drops by 10 on
  a logout or world hop while mid-course. Shows "???" instead of a number until it's actually confirmed this session
  (either by entering the course fresh through the gate, or by that chat message), rather than risking a stale guess.
- **Loot and GP tracking**: parsed live from the Agility dispenser's own reward chat message, with your looting bag's
  actual contents used as a periodic ground-truth resync. A reminder to open the looting bag once appears on startup
  if the plugin finds your last session ended mid-course.
- **Blighted supply counts**: food and potions from the dispenser, shown when playing on an ironman account or with
  Alchemy valuation selected.
- **GP/hr and XP/hr**: reset immediately on logout so away-time doesn't quietly drag the rate down.
- Tracking and the overlay stay active if you fall into the dungeon beneath the course (e.g. after a failed
  obstacle), and pick back up once you return to the surface.

## Configuration

- **Overlay position** - where to place the stat box on screen.
- **Valuation mode** - Auto picks Grand Exchange pricing for normal accounts and Alchemy value for any ironman
  account type (re-checked on login), or you can force either one.
- **Highlight next obstacle** - toggle the obstacle guide overlay on or off.
- **Highlight color** - the color of the obstacle outline and fill (green by default).
