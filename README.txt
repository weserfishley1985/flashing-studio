Flashing Studio
Open index.html in a current desktop Chrome or Edge browser. No installation needed. Use npm install and npm run build with Node 24 to rebuild from source.

Click on the grid to place corners. Each grid interval is 1/2 inch with snapping enabled. Drag to change a corner, undo with Ctrl+Z, and press Enter to finish. Edit fields using Enter or Tab. Positive directions turn clockwise on the screen. Bends are changes of direction up to 180 degrees. Add hems and paint side after finishing. Export a PDF before closing. The most recent drawing set and manual points are saved in browser storage when available. Finish an imported trace to save its profile. Save project exports a separate copy for moving or sharing.

For photos use a straight-on end view, high contrast, and a plain light background. The trace estimates an open centerline, not a 3D shape. Select a region to isolate the profile. Use Clear points to trace manually over the image. Set one known section length and verify every dimension, bend direction and hem against the actual part before fabrication. PDF pages use the same image workflow. No perspective calibration.
DWG and DXF use projected visible model space. RVT uses projected exterior walls and roofs where available, not arbitrary Revit details. Select a path from the list or Shift-click a line. Open ZIP contents one at a time. External references are not resolved. Confirm file units or override with a known length. Large, linked, unsupported or encrypted drawings may require exporting a simpler section.
PNG, JPEG and WebP are recommended. Other image formats depend on browser decoding. HEIC/HEIF may use a JPEG preview or request permission for an online HEIC decoder from jsDelivr. RAW support is limited to readable previews. Files are processed in the browser.
Native reader credits and licenses are in native/. The DWG adapter has been extended to read DXF. PDF.js is Apache 2.0. JSZip is used under MIT.


Drawing sets
Finish a drawing, then choose Sheets & PDF. Drawing edits the selected profile, Sheet controls the common title block, Hems & S.O. sets each end and the approved stretchout, and Layout controls dimensions and positioning. Use Add drawing, Duplicate and Earlier/Later to assemble pages. Save project downloads a JSON file that can be reopened. Download PDF renders the entire set at 300 dpi. Print at actual size. Auto fit marks reduced drawings NTS. Check the preview for overlaps and clipping at manual scales. Nominal S.O. is the sum of leg lengths and specified returns in inches, before bend adjustments. Confirm blank sizes separately. Paper angles are included angles, while the editor uses change of direction. End gaps are schematic.
Trace filter
For a scanned Taylor Custom Trim Order, select the image, expand Taylor four-box sketch and choose a box or Download four-box trace review. The report runs all four regions without human point edits. The filter suppresses red ink and pale grids, simplifies pen jitter and resolves some branches at arrows and handwritten angles. Uncheck Filter handwriting and dimensions for the older trace, especially for colored profiles or fine details. A crop, scale and visual check are still required for measured work. Trace review does not read handwritten dimensions or select hem settings.


Measurement recognition (experimental)
Select files, open Taylor four-box sketch and choose Download dimension review or select a box. Review the proposed inch values and flags before finishing. Use Open project to load a saved JSON drawing set.
The reader uses dark pen shapes, rotated labels, fraction patterns, red form totals and geometric cues. Overwrites may be inferred from the remaining stretch-out, symmetry or assumed matching ends. Open hem cues propose a gap and return. Confirm both the gap and side. Kicks may assume 135 degrees. Roof pitch estimates, hook offsets and parallel locks require review. Check every measurement before fabrication. These forms were used for tuning.

