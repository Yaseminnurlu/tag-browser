# Tag Browser

## Overview

This project is a Tag Browser screen built using Jetpack Compose and Material 3.  
It demonstrates the use of FlowRow and FlowColumn to create a responsive, wrapping layout of selectable chips.


## Features

### FlowRow (Tags Section)
- Displays a dynamic list of tags using `FlowRow`
- Chips automatically wrap to the next line when screen width is exceeded
- Uses `FilterChip` for selectable tags

### FlowColumn (Selected Tags Section)
- Displays selected tags using `FlowColumn`
- Tags stack vertically and wrap into additional columns when needed
- Uses `AssistChip` for selected items display

### Interaction
- Users can tap chips to select or deselect tags
- Selected state updates immediately
- A "Clear Selection" button resets all selections
- A card displays the total number of selected tags


## Material 3 Components Used
- FilterChip
- AssistChip
- Button
- ElevatedCard
- Divider
- Text
- MaterialTheme


## Screenshots

<img width="212" height="347" alt="Screenshot 2026-02-24 at 12 40 35 PM" src="https://github.com/user-attachments/assets/4d44413e-0f41-41f1-a1a2-208ca49d7323" />



## AI Disclosure

ChatGPT was used to assist with layout structuring and understanding FlowRow/FlowColumn usage.  
All code was reviewed, tested, and modified by me.
