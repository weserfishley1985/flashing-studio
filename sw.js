const root=self.registration.scope
const prefix='flashing-studio-'+root+'-'
const version=prefix+'d6fb9cd1e0205e6d'
const assets=['index.html','manifest.webmanifest','icon-192.png','icon-512.png'].map(f=>new URL(f,root).href)
self.addEventListener('install',e=>e.waitUntil((async()=>{
 const cache=await caches.open(version)
 await cache.addAll(assets.map(a=>new Request(a,{cache:'reload'})))
 await self.skipWaiting()
})()))
self.addEventListener('activate',e=>e.waitUntil((async()=>{
 for(const k of await caches.keys())if(k.startsWith(prefix)&&k!==version)await caches.delete(k)
 await self.clients.claim()
})()))
self.addEventListener('fetch',e=>{
 if(e.request.method!=='GET')return
 const url=new URL(e.request.url)
 url.search='';url.hash=''
 const key=url.href===root?assets[0]:url.href
 if(assets.includes(key))e.respondWith(caches.open(version).then(c=>c.match(key)).then(r=>r||fetch(e.request)))
})
