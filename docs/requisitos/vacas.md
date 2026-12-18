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

## Abierto

1. **Tamaño y sitio de la imagen:** se decide probándolo con la imagen real. De partida: un
   cuadrado de 0,75 bloques centrado en la cabeza, justo delante del hocico
   (`BaityFaceLayer.SIZE`, `CENTER_Y`, `FRONT_Z`).
2. **Recursos reales:** de momento hay audio, cara y partícula provisionales (un pitido y una cara
   amarilla con «PROVISIONAL»).
