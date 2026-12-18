# Vacas de Baity

## Decidido

- 2026-12-18: es un **mod aparte** hecho desde la plantilla (Fabric + NeoForge, todas las 26.x).
- 2026-12-18: id **`dos_vacas`**, nombre **«Imagina que tienes 2 vacas»**, paquete **`dosvacas`**.
- 2026-12-18: animales: **vaca** (con sus variantes templada, cálida y fría) y **champiñaca**.
- 2026-12-18: el audio suena **al nacer el ternero**, una vez por cría, desde el servidor: lo oyen
  los jugadores a **16 bloques**, en la categoría **«Criaturas» (`NEUTRAL`)**. Quien no quiera oírlo
  lo baja ahí: **sin configuración** propia (ni para audio, ni partículas, ni cara).
- 2026-12-18: los corazones se cambian por «baitys» **solo en vacas y champiñacas**; el resto de
  animales sigue con corazones. Las «baitys» se comportan **igual que los corazones** (cantidad,
  movimiento, duración y tamaño); solo cambia la textura.
- 2026-12-18: llevan la cara **todos los terneros** de vaca y champiñaca (también los del huevo de
  spawn o generados en el mundo): basta con `isBaby` al dibujar, sin guardar ni sincronizar nada.
- 2026-12-18: la cara es **una imagen grande** pegada delante del ternero, con su resolución
  original; **gira con la cabeza** (no es un *billboard*) y desde atrás no se ve. **Fondo
  transparente**, sin recorte en círculo.
- 2026-12-18: el usuario aporta el **audio** (`.ogg` mono) y el **avatar** (`.png`). Se **publica en
  Modrinth** (decisión del usuario: es una imagen pública y ya hay contenido parecido de la
  comunidad).
- 2026-12-18: **cara**: la cabeza del avatar del canal de YouTube (800×800, la mayor resolución), solo
  la cabeza, sin fondo, rata ni hombros.
- 2026-12-18: las **vacas adultas enamoradas** (al darles trigo) llevan la cara del emote de Twitch
  **«baityFeliz»** hasta que crían o se les pasa el enamoramiento. Como vanilla no envía «enamorada»
  al cliente, cada loader lo sincroniza con un *attachment* (NeoForge no deja añadir datos
  sincronizados a entidades vanilla).
- 2026-12-18: las «baitys» son el emote animado **«baityBaitychiquito2»** (54 fotogramas de 40 ms, a
  su velocidad); se mueven, crecen y duran como los corazones.
- 2026-12-18: **audio**: «Imagina que tienes dos vacas» del vídeo de BaityBait «Los videojuegos
  hacen trampa» (https://www.youtube.com/watch?v=lhZ8YyHZpc0, 3:46,18–3:47,62), en `.ogg` mono a
  44,1 kHz, normalizado.
- 2026-12-18: la **cara feliz** de las adultas tapa **exactamente la cara de la vaca** (8×8 píxeles
  del modelo, 0,5 bloques), no más.

## Abierto

1. **Tamaño y sitio de la cara del ternero:** 0,75 bloques centrada en la cabeza
   (`BaityFaceLayer.LOOKS`), probada con la imagen real.
