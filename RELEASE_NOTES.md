**Glass Browser 1.4.1** is a personal Android browser built on Chromium WebView. It has a Safari-inspired liquid glass interface.

### Interface
- **Floating liquid glass search bar.** Real-time blur, edge refraction and an optional convex 3D look. A glow follows your finger, and the capsule stretches toward it.
- **Status bar that adapts to every page.**
  - Pages with a fixed header get the header's solid color.
  - Other pages flow under a soft blur.
  - Icons switch between light and dark automatically.
- **Liquid glass everywhere.** Menus, the close-all capsule, the find-on-page bar, the translate pill, toasts, the settings switches and sliders, and the download buttons.
- **Adjustable animations.** A global speed slider, a selectable tab close animation and a selectable bar-swipe transition (blur, page turn, slide, fade, zoom, card deck).
- **Light, dark and clear glass tones**, plus a docked Chrome-style bar layout as an alternative.

### Browsing
- **Swipe tabs on the bar.** Swipe the center capsule sideways to switch tabs. The whole transition follows your finger, including the status bar.
- **Tab switcher.** A page that is still scrolling keeps scrolling inside its card and slows down naturally. Grid overview, swipe to close, close all and a private mode with a separate storage profile.
- **Search panel.** Results, bookmarks and history tabs (swipe between them), suggestions with site icons, and long-press to copy or delete an entry.
- **Find on page, text size per site, and a long-press menu for links and images.** The menu offers open in new tab, copy, share and save image.
- **In-place page translation** with an animated glass pill.
- **Built-in ad blocking** (filter list plus cosmetic hiding) and user scripts.
- **Downloads.** A completion capsule and a glass downloads screen with swipe to delete.
- **Full web support.**
  - File upload.
  - Fullscreen video.
  - Camera, microphone and location permission prompts.
  - Pop-up windows that open as new tabs.
  - A soft blur while a page loads, which can be turned off.
- **Start page.** Editable tiles, Frequently visited sites and recently opened pages.
- **Back gesture.** Steps back through pages. It only leaves the app from the start page.

### Other
- **Hungarian and English interface.** Follows the phone language by default.
- **Google sign-in, saved passwords and activity** open inside the settings.
- **Requests the highest refresh rate** of the display (for example 120 Hz).

Requires Android 8.0 or newer. Some glass effects need Android 13 or newer.

### What's new in 1.4.1
- YouTube links shared in Messenger, Facebook, Instagram or Google results (wrapped in their redirect pages) now also open in Lucent

### 1.4.0
- YouTube links always open in Lucent when it is installed – also when another app (Messenger, Facebook…) sends them straight to the browser, and instead of the official YouTube app

### 1.3.2
- Downloads keep their real file name and type. Names with several dots (for example `App_1.0.0.apk`) were cut at the first dot and saved as `.bin`; now the name from the server is used, so APKs download as APKs and can be installed.
- The same file is no longer downloaded twice when a site fires the download twice.
- Downloads send the page they were started from (Referer), which some download sites require.

### 1.3.1
- Downloading a file no longer leaves an empty black tab behind: if the download opened its own tab, that tab closes and you are back on the page you started it from.

### 1.3.0
- **Liquid glass docked bar.** New setting "Glass on the docked bar": the docked (top or bottom) bar can be liquid glass too, with the page running underneath it.
- **The bar no longer covers cookie banners and bottom dialogs.** Full-height overlays (for example consent windows) now leave room for the bar, so their buttons stay tappable.
- **Pages that failed to load.** The X-Requested-With header is no longer sent (some sites' firewalls dropped the connection because of it). A reset or timed-out connection is retried once automatically. When it still fails, a glass-styled error page offers Retry and Open in another browser.

### 1.2.0
- The edge of the glass is no longer a flat white line: the light takes on the colour of the page behind it (like Kyant's glass). The "rim" setting still turns it on and off

### 1.1.1
- "Close all" closes every tab right away (no confirmation) and opens the start page; fixed a crash.

### 1.1.0
- Tab switcher: a liquid glass "Close all" capsule above the bar; the tab group selector at the top was removed.

### 1.0.3
- Plain http:// sites load again (no more ERR_CLEARTEXT_NOT_PERMITTED).

### 1.0.2
- Glass Browser now appears in other apps' "Open with" lists (for example links in YouTube video descriptions), including apps that only offer Custom Tabs browsers.

### 1.0.1
- Download notifications show the browser's own icon in the status bar, with progress and a "Download complete" notification that opens Downloads.
- Downloaded files open in the matching app (correct file address and type), APKs can be installed.
