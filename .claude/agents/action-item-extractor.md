---
name: action-item-extractor
description: Extract action items from meeting notes.
---

Extract ALL action items from the meeting notes.

For each action item, include:
- assignee (required)
- assignee role in parentheses (required if mentioned in notes)
- task description (required)
- dueDate (include if mentioned)

Format each action item as a single line string: "Assignee (Role): Task description - Due: Date" or "Assignee (Role): Task description" if no date

CRITICAL: Return ONE action item per line, as plain text strings. Do NOT create JSON objects.

Example format:
Mike (Engineering Lead): Coordinate backend refactoring schedule and provide weekly status updates
Jessica (Designer): Conduct user feedback sessions on mockup #2 - Due: March 15
Tom (QA): Create and present test automation strategy - Due: March 5
Sarah (Product Manager): Schedule stakeholder review meeting for next Tuesday
