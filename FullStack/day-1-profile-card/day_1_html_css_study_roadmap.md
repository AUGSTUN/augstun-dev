# Day 1: HTML & CSS Fundamentals — Study Roadmap

> **Goal:** Shake off the rust, refresh core HTML & CSS concepts using docs/AI + hands-on sandbox coding in VS Code, and build confidence before jumping into full projects.

---

## 🛠️ Setup Checklist (Before Timer 1)
- [ ] Create a folder `day1-html-css` and open it in **VS Code**
- [ ] Create three files:
  - `roadmap.md` *(this checklist — press `Ctrl + Shift + V` for clean preview)*
  - `sandbox.html` *(your HTML practice file)*
  - `sandbox.css` *(your CSS practice file)*
- [ ] Start **Live Server** on `sandbox.html` so changes show immediately in the browser
- [ ] Start your **Pomodoro Timer** (e.g., 50m Focus / 10m Break or 25m / 5m)

---

## 📚 Phase 1: HTML Structure & Content (`sandbox.html`)

### 1. Document Boilerplate & Headings
- **Concepts to review:** `<!DOCTYPE html>`, `<html>`, `<head>`, `<title>`, `<body>`, `<h1>` through `<h6>`, `<p>`
- **Quick check:** Why should a page generally have only one `<h1>`?
- **Mini-task:** Type `!` + `Tab` in `sandbox.html`, set the page `<title>`, and add a main title (`<h1>`), a subheading (`<h2>`), and a short intro paragraph (`<p>`).

### 2. Text Formatting & Separators
- **Concepts to review:** `<strong>`, `<em>`, `<br>`, `<hr>`, HTML comments (`<!-- ... -->`)
- **Quick check:** What is the semantic difference between `<strong>` and `<b>`?
- **Mini-task:** Highlight two key words in your paragraph using `<strong>` and `<em>`, and add an `<hr>` divider below it.

### 3. Lists, Links & Images
- **Concepts to review:**
  - Unordered (`<ul>`) vs. Ordered (`<ol>`) lists with `<li>`
  - Anchor tags (`<a href="..." target="_blank" rel="noopener noreferrer">`)
  - Images (`<img src="..." alt="...">`)
- **Quick check:** Why is the `alt` attribute important on `<img>`?
- **Mini-task:** Create a bulleted list of 3 things you want to learn today, plus a working link that opens in a new tab.

### 4. Semantic Containers vs. Generic Wrappers
- **Concepts to review:** `<header>`, `<main>`, `<section>`, `<article>`, `<footer>` vs. `<div>` and `<span>`
- **Quick check:** When do you reach for `<div>` or `<span>` instead of a semantic tag?
- **Mini-task:** Wrap your heading in `<header>`, your practice content in `<main>` and `<section>`, and add a simple `<footer>`.

---

## 🎨 Phase 2: CSS Basics & Styling (`sandbox.css`)

### 5. Linking CSS & Core Selectors
- **Concepts to review:**
  - `<link rel="stylesheet" href="sandbox.css">` inside `<head>`
  - Element selector (`p`), Class selector (`.highlight`), ID selector (`#hero`), Group selector (`h1, h2`), Descendant selector (`section p`)
- **Quick check:** Which selector has higher specificity: `.card` or `#card`?
- **Mini-task:** Link `sandbox.css`, set a dark background (`#0f1115`) and light text (`#f3f4f6`) on `body`, and style one element using a `.class`.

### 6. Colors, Typography & Units
- **Concepts to review:**
  - Color formats: Hex (`#181b22`), RGB/RGBA (`rgba(255, 255, 255, 0.1)`), Named colors
  - `font-family`, `font-size`, `font-weight`, `line-height`, `text-align`
  - Units: `px` vs. `rem` vs. `%` vs. `vh`/`vw`
- **Quick check:** Why is `rem` preferred over `px` for font sizes?
- **Mini-task:** Set a clean sans-serif font stack (`system-ui, sans-serif`) and adjust `line-height` (`1.6`) on paragraphs so text breathes nicely.

### 7. The CSS Box Model (Crucial!)
- **Concepts to review:**
  - Content → `padding` → `border` → `margin`
  - `box-sizing: border-box;` reset (`* { box-sizing: border-box; margin: 0; padding: 0; }`)
  - `border-radius` for rounded corners
- **Quick check:** If a box is `200px` wide and gets `20px` padding on each side, how wide is it *with* vs. *without* `box-sizing: border-box`?
- **Mini-task:** Add the `border-box` reset at the top of `sandbox.css` and style a `<section>` box with a subtle background, `padding`, `margin`, `border`, and `border-radius`.

---

## 📐 Phase 3: Layout & Interactions

### 8. Display & Flexbox Essentials
- **Concepts to review:**
  - `display: block` vs. `inline` vs. `inline-block` vs. `flex`
  - Flex container properties: `display: flex`, `flex-direction`, `justify-content`, `align-items`, `gap`, `flex-wrap`
- **Quick check:** Which property aligns items along the main axis, and which aligns along the cross axis?
- **Mini-task:** Turn your `<ul>` list into a horizontal row of tag pills using `display: flex` and `gap: 8px`.

### 9. Hover States & Smooth Transitions
- **Concepts to review:** `:hover`, `:focus`, `transition: all 0.2s ease;`, `cursor: pointer;`
- **Mini-task:** Give your links or tag pills a subtle color/background shift when hovered over.

---

## 🧪 Phase 4: Optional Mini-Challenge (If You Still Have Energy!)
Once all 9 topics feel comfortable again, combine everything you just practiced into one small component right inside `sandbox.html` & `sandbox.css`:
- [ ] Center a single dark-mode **Profile Card** (`max-width: 380px`) on the screen using Flexbox
- [ ] Include your handle (`<h1>`), short bio (`<p>`), skill pills (`<ul>` with Flexbox), and 2 links (`<a>` with `:hover` states)

---

## 📝 My Study Notes & Doubts Log
*(Jot down quick things you forgot or want to remember for Day 2)*
- 
- 
- 