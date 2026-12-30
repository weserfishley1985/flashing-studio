# Flashing Studio

[**Open Flashing Studio in your browser**](https://weserfishley1985.github.io/flashing-studio/)

Draw custom metal flashing profiles, import sketches and export dimensioned PDF sheets. Click point to point on the grid, finish the drawing and adjust the lengths and angles. The app keeps the latest draft in this browser when storage is available. Use Save project to keep an editable copy. No account or installation is required.

**Review every dimension, bend, hem direction and stretch-out before fabrication.** Automatic tracing and handwritten measurement recognition are experimental. Some values are inferred.

[Detailed instructions](README.txt) · [App and editable source archive](Flashing-Studio-Public.zip)

## Contributing

Extract the archive in a separate working folder and open the Flashing-Studio directory. With Node 24, run `npm install` and `npm run build`. Run `npm test` in Chrome. Submit index.html, sw.js, manifest.webmanifest, both icon PNGs and the updated source archive together in a pull request. Keep customer drawings and project files out of this public repository. GitHub Pages publishes the root of main.

## GitHub Pages

In Settings → Pages, use **Deploy from a branch**, select `main` and choose `/ (root)`. Keep `index.html` and `.nojekyll` at the repository root. GitHub publishes the prebuilt app when changes land on main. The custom publishing workflow stays disabled.
