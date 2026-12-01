# Gaming Tournament / Squad Registration Form

## Project Overview
Build a dark-mode **Gaming Tournament / Squad Registration Form** using semantic HTML5 and modern CSS. This project covers essential form controls, built-in browser validation, accessible label pairing, and dark UI styling.

---

## Core Requirements & HTML Elements

### 1. Player Identity (`<input>` + `<label>`)
- **Full Name:** `type="text"`, `required`, `placeholder="Enter your full name"`
- **In-Game Name / Riot ID:** `type="text"`, `required`, `placeholder="e.g., AUGSTUN#1234"`
- **Email Address:** `type="email"`, `required`, `placeholder="player@example.com"`
- **Team Passcode / Password:** `type="password"`, `minlength="6"`, `required`

### 2. Squad & Role Preferences (`<select>` & `<input type="radio">`)
- **Primary Role (`<select>`):**
  - Duelist
  - Controller
  - Sentinel
  - Initiator
- **Preferred Server (`<fieldset>` + `<legend>` + `type="radio"`):**
  - Mumbai
  - Singapore
  - Tokyo

### 3. Availability & Rules (`<input type="checkbox">`)
- **Available Match Days:**
  - Friday
  - Saturday
  - Sunday
- **Terms Confirmation:**
  - Single `required` checkbox: *"I agree to the tournament rules and fair-play guidelines."*

### 4. Additional Notes & Submission (`<textarea>` & `<button>`)
- **Team / Bio Notes:** `<textarea rows="3" placeholder="Share your rank, past tourney experience, or team name..."></textarea>`
- **Submit Button:** `<button type="submit">Register Squad</button>`

---

## HTML Best Practices Checklist
- [ ] Every `<input>`, `<select>`, and `<textarea>` has a matching `<label for="id">`.
- [ ] All inputs include a `name` attribute so form data is structured properly.
- [ ] Radio buttons in the same group share the exact same `name` attribute (e.g., `name="server"`).
- [ ] Semantic tags (`<form>`, `<fieldset>`, `<legend>`) are used instead of plain `<div>` wrappers everywhere.

---

## CSS Styling Goals (Stretch Tasks)
- **Theme:** Dark background (`#0b0d12`) with a subtle card surface (`#141821`) and `1px solid rgba(255, 255, 255, 0.08)` border.
- **Inputs:** Consistent padding (`10px 14px`), rounded corners (`8px`), and a clear `:focus` ring (`outline` or `box-shadow`).
- **Button:** High-contrast accent fill with smooth `:hover` transition (`0.2s ease`).