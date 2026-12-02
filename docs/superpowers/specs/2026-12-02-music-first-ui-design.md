# Kanade: Music-first Home and Now Playing

## Intent
Get to playable music sooner on Home, then let the song artwork and lyrics lead on the player. Keep Kanade's existing identity and glass navigation.

## Direction
- Selected: Spotify-inspired Home hierarchy plus Apple Music-inspired focused player. Adapt the patterns, not the branding or assets.
- Alternative: Poweramp-style information density. Faster access to more controls, but too busy for the requested player.
- Alternative: Only adjust colors and shapes. Lower effort, but does not fix the Home hierarchy.

## Home
Reduce only the featured carousel height, so Quick Picks and Recently Played can come into view earlier. Preserve its full-width styling, slide order, default Speed dial slide, typography, and actions. Keep existing editable shelf order and hidden sections, existing online/offline data, and working playback entry points. Do not manufacture content for an empty library.

## Now Playing
In portrait, show a single-line song title, existing queue artwork stack, and readable centered synchronized lyrics. Keep seekbar, visualizer, and transport in a single glass control panel. Increase contrast behind text without removing existing video behavior; continue using the artwork fallback when video is unavailable. Keep layouts, queue actions, timed lyrics, and accessibility settings working. On short or wide windows prioritize reachable controls and prevent clipped contents.

## Non-goals and constraints
Do not change bottom navigation or mini-player glass, shared chrome rendering, playback, providers, track rights, or user settings. Add no dependency or new playback permissions. Ship on a separate branch, not merged into main.

## Verification
Run Android CI. Check a small portrait window, landscape, light and dark themes, short and long titles, local tracks, video tracks when available, and Reduce Motion. Compare the navbar and mini-player with main and verify that both remain glass. Report separately what was and was not tested on an Android device.
