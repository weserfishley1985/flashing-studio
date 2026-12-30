# Flashing Studio

[**Open Flashing Studio in your browser**](https://weserfishley1985.github.io/flashing-studio/)

Draw custom metal flashing profiles, import sketches and export dimensioned PDF sheets. Click point to point on the grid, finish the drawing and adjust the lengths and angles. Use Save project to keep an editable copy before closing the tab.

**Review every dimension, bend, hem direction and stretch-out before fabrication.** Automatic tracing and handwritten measurement recognition are experimental. Some values are inferred.

[Detailed instructions](README.txt) · [App and editable source archive](Flashing-Studio-Public.zip)

## Contributing

Extract the archive in a separate working folder. With Node 24, run `npm install` and `npm run build`. Test the rebuilt index.html and submit it along with the updated source archive in a pull request. Keep customer drawings and project files out of this public repository. GitHub Pages publishes the root of main.

## GitHub Pages

In Settings → Pages, use **Deploy from a branch**, select `main` and choose `/ (root)`. Keep `index.html` and `.nojekyll` at the repository root. GitHub publishes the prebuilt app when changes land on main. The custom publishing workflow stays disabled.
