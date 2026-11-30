# Architecture et répartition des classes

## 1. Quel type d'architecture

L'application suit une **architecture en couches avec MVVM** — ce n'est pas du MVC.

- **Couche UI** (`ui/`) : écrans Compose + ViewModels. Le ViewModel détient l'état de l'écran et appelle le repository ; il ne fait ni requête API ni SQL directement.
- **Couche données** : `data.repository` est la source unique que l'UI interroge ; il répartit vers `data.local` (Room) ou `data.remote` (Retrofit).
- **`model/`** : types et fonctions communs aux deux couches.

Différence avec le MVC : en MVC, la Vue est un layout XML, le Contrôleur est l'Activity, le Modèle est la donnée. Ici, Compose est la vue, le ViewModel joue le rôle de détenteur d'état / présentateur, et le repository est le médiateur qui choisit entre cache local et API.

## 2. Schéma des couches

```mermaid
flowchart TB
    subgraph UI["ui/ — Isabelle (sauf medicaments)"]
        E["Écrans Compose"]
        VM["ViewModels"]
    end
    subgraph REPO["data.repository — Xuefeng"]
        R["LisMoiRepository"]
    end
    subgraph LOCAL["data.local — Xuefeng"]
        DB[("Room : AppDatabase + DAO")]
    end
    subgraph REMOTE["data.remote — Xuefeng"]
        API["SanteCanadaApi (Retrofit)"]
    end
    subgraph MODEL["model — commun"]
        M["TypeNumero · NumeroTrouve · normaliser()"]
    end
    E --> VM --> R
    R --> DB
    R --> API
    DB --> M
    API --> M
    R --> M
```

## 3. Qui possède quoi

| Couche / package | Propriétaire | Contenu |
|---|---|---|
| `ui.accueil`, `ui.lire`, `ui.historique`, `ui.navigation`, `ui.theme`, `ui.composants` | Isabelle | Écrans Accueil, Lire, Confirmation, Historique, navigation, thème, composants communs |
| `ui.medicaments` | Xuefeng | `MesMedicamentsEcran`, `MesMedicamentsViewModel` |
| `camera`, `lecture`, `voix` | Isabelle | CameraX, ML Kit, vote des numéros, extraction, préparation voix, TTS |
| `data.local` | Xuefeng | Entités Room, DAO, `AppDatabase`, TypeConverter, catégories par défaut |
| `data.remote` | Xuefeng | `SanteCanadaApi`, DTO, configuration JSON, constantes réseau |
| `data.repository` | Xuefeng | `LisMoiRepository`, règle de concordance, cache, `ResultatIdentification` |
| `model` | Les deux | `TypeNumero`, `NumeroTrouve`, `normaliser()` ; modification par PR approuvée |

## 4. Diagramme de classes

```mermaid
classDiagram
    direction TB

    package model {
        enum TypeNumero { DIN NPN }
        class NumeroTrouve {
            +String numero
            +TypeNumero type
        }
        class Normaliser {
            +normaliser(texte: String): String
        }
    }

    package data.remote {
        class ProduitDpd {
            +Int drugCode
            +String din
            +String nomMarque
            +String fabricant
        }
        class IngredientDpd {
            +Int drugCode
            +String nom
            +String concentration
            +String unite
        }
        interface SanteCanadaApi {
            +chercherParDin(din: String): List~ProduitDpd~
            +ingredients(drugCode: Int): List~IngredientDpd~
        }
    }

    package data.local {
        class Categorie
        class ProduitReference
        class IngredientReference
        class Medicament
        class Lecture
        interface CategorieDao
        interface ProduitReferenceDao
        interface MedicamentDao
        interface LectureDao
        class AppDatabase
    }

    package data.repository {
        class LisMoiRepository
        class MedicamentIdentifie
        class ResultatIdentification
    }

    package ui.medicaments {
        class MesMedicamentsEcran
        class MesMedicamentsViewModel
    }

    LisMoiRepository --> SanteCanadaApi
    LisMoiRepository --> ProduitReferenceDao
    LisMoiRepository --> MedicamentDao
    LisMoiRepository --> LectureDao
    LisMoiRepository --> CategorieDao
    MesMedicamentsViewModel --> LisMoiRepository
    MesMedicamentsEcran --> MesMedicamentsViewModel
```

`ResultatIdentification` est une classe scellée (sealed) : `Identifie`, `NumeroInconnu`, `NonConcordant`, `HorsLigneSansCache`, `ErreurReseau`, `ProduitNaturelNonPrisEnCharge`.

## 5. Flux d'appel typique

1. `LireEcran` (Isabelle) affiche l'aperçu caméra ; `AnalyseurEtiquette` transmet le texte lu au `VoteurNumeros`.
2. Un numéro confirmé est passé au `LireViewModel`, qui appelle `LisMoiRepository.identifier(numero, texteLu)`.
3. Le repository cherche d'abord le cache Room ; si absent, appelle `SanteCanadaApi` (DPD), puis vérifie nom / ingrédient / concentration avec `normaliser()`.
4. Il renvoie un `ResultatIdentification` ; le ViewModel Isabelle le traduit en message écran et vocal.
5. Après confirmation utilisateur, le repository écrit `Medicament` et `Lecture` en Room ; les `Flow` mettent à jour l'historique et la liste « Mes médicaments ».
