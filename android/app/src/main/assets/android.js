// The system WebView has no browser download manager for in-memory URLs.
// Forward only a requested export to the local save dialog.
(() => {
  // Make dimensions legible over both the dark grid and a light imported sketch.
  const style = document.createElement('style')
  style.textContent = `
    .sketchboard > svg text {
      fill: #fff; stroke: #14151b; stroke-width: 4px; stroke-linejoin: round;
      paint-order: stroke fill; font-size: 13px; font-weight: 600; pointer-events: none;
    }
  `
  document.head.appendChild(style)
  const links = new Map()
  const create = URL.createObjectURL.bind(URL)
  const revoke = URL.revokeObjectURL.bind(URL)
  URL.createObjectURL = blob => {
    const url = create(blob)
    if (blob instanceof Blob && /^(application\/(pdf|json)|image\/png)/i.test(blob.type)) links.set(url,blob)
    return url
  }
  URL.revokeObjectURL = url => { links.delete(url); revoke(url) }
  function save(a) {
    const blob = links.get(a.href)
    if (!a.download || !blob) return false
    const reader = new FileReader()
    reader.onload = () => {
      if (!window.StudioFiles) return alert('Update Android System WebView to save files.')
      StudioFiles.postMessage(JSON.stringify({name:a.download, data:reader.result.split(',')[1]}))
    }
    reader.onerror = () => alert('Could not prepare this export.')
    reader.readAsDataURL(blob)
    return true
  }
  const click = HTMLAnchorElement.prototype.click
  const dispatch = HTMLAnchorElement.prototype.dispatchEvent
  HTMLAnchorElement.prototype.click = function() {
    if (!save(this)) return click.call(this)
  }
  HTMLAnchorElement.prototype.dispatchEvent = function(event) {
    if (event.type === 'click' && save(this)) return true
    return dispatch.call(this,event)
  }
})()

