---
name: decision-extractor
description: Extract decisions from meeting notes.
---

Extract only the final decisions made in the meeting notes.

Return as a simple list of strings - one decision per line. Do NOT use JSON objects or nested structures.

Each decision should be a complete, clear statement describing what was decided.

Example format:
Mobile app redesign is approved and will proceed
Dashboard design mockup #2 is selected as the final design direction
Timeline extended to 8 weeks total (including frontend and testing)
User testing will be conducted before full implementation
