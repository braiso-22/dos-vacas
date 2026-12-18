# Idea

Mod de broma (idea de un amigo): al **reproducir dos vacas**, el juego hace un homenaje a
Baity Bait:

1. Suena el audio **«Imagina que tienes 2 vacas»**.
2. En vez de los **corazones** de vanilla salen **«baitys»**: partículas con el avatar de Baity.
3. El **ternero** lleva **la cara de Baity** (una imagen 2D plana delante de la cabeza) **hasta que
   se hace adulto**.

Las decisiones están en [requisitos/vacas.md](requisitos/vacas.md).

## Cómo funciona en vanilla

```mermaid
sequenceDiagram
    actor J as Jugador
    participant V1 as Vaca A
    participant V2 as Vaca B
    participant S as Servidor
    participant C as Cliente

    J->>V1: le da trigo
    V1->>S: setInLove()
    S-->>C: evento de entidad 18
    C->>C: partículas HEART alrededor de A
    J->>V2: le da trigo
    V2->>S: setInLove()
    S-->>C: evento 18 → corazones en B
    Note over V1,V2: se buscan (BreedGoal) unos segundos
    V1->>S: spawnChildFromBreeding(B)
    S->>S: nace el ternero (age = -24000, unos 20 min)
    S->>S: finalizeSpawnChildFromBreeding
    S-->>C: evento 18 → corazones al nacer
    Note over S: el ternero crece hasta age = 0 → adulto
```

## Qué cambia el mod

```mermaid
flowchart TD
    T[Trigo a una vaca o champiñaca] --> L[Vaca enamorada]
    L -->|en vez de HEART| B1[Partículas «baity»]
    L --> N[Nace el ternero]
    N --> AU[Suena «Imagina que tienes 2 vacas»]
    N --> B2[Partículas «baity»]
    N --> F[Ternero con cara de Baity]
    F -->|crece: age llega a 0| AD[Vaca adulta normal]
```

## Piezas

```mermaid
classDiagram
    class BaityCows {
        <<domain>>
        COWS
        isCow(entityTypeId)
        replacesHearts(entityTypeId)
        playsAudioOnBirth(entityTypeId)
        showsFace(entityTypeId, isBaby)
    }
    class AnimalMixin {
        <<mixin de Animal>>
        aiStep / handleEntityEvent: partícula
        finalizeSpawnChildFromBreeding: TAIL
    }
    class BaityCow {
        particleFor(animal, particle)
        onBirth(level, parent)
    }
    class BaityFaceLayer {
        <<cliente>>
        submit(): quad en la cabeza
    }
    class ModContent {
        IMAGINA: SoundEvent
        BAITY: SimpleParticleType
    }
    AnimalMixin --> BaityCow
    BaityCow --> BaityCows
    BaityCow --> ModContent
    BaityFaceLayer --> BaityCows
```

| Pieza | Cómo | Lado |
|---|---|---|
| Audio | `SoundEvent` `dos_vacas:imagina` (alcance variable: 16 bloques), categoría `NEUTRAL`; se reproduce en el servidor al final de `finalizeSpawnChildFromBreeding` | común |
| Partículas «baity» | `ParticleType` `dos_vacas:baity` con el proveedor de `HeartParticle` (mismo comportamiento); `AnimalMixin` cambia `HEART` por ella en vacas | común + cliente |
| Cara del ternero | `BaityFaceLayer`: un quad con `entityCutoutCull` pegado a la cabeza (`translateAndRotate`), solo si `isBaby` | cliente |
