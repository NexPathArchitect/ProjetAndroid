# Architecture générale — Lis-moi ça

## 1. Type d'architecture

L'application suit une **architecture en couches avec MVVM** — ce n'est pas du MVC.

- **Couche UI** (`ui/`) : écrans Compose + ViewModels. Le ViewModel détient l'état de l'écran et appelle le repository ; il ne fait ni requête API ni SQL directement.
- **Couche données** : `data.repository` est la source unique que l'UI interroge ; il répartit vers `data.local` (Room) ou `data.remote` (Retrofit).
- **`model/`** : types et fonctions communs aux deux couches.

Différence avec le MVC : en MVC, la Vue est un layout XML, le Contrôleur est l'Activity, le Modèle est la donnée. Ici, Compose est la vue, le ViewModel joue le rôle de détenteur d'état / présentateur, et le repository est le médiateur qui choisit entre cache local et API.

## 2. Schéma des couches

```mermaid
flowchart TB
    subgraph UI["ui/ — Isabelle sauf medicaments"]
        E["Écrans Compose"]
        VM["ViewModels"]
    end
    subgraph MED["ui.medicaments — Xuefeng"]
        ME["Mes médicaments : écran + ViewModel"]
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
    E --> VM
    ME --> R
    VM --> R
    R --> DB
    R --> API
    DB --> M
    API --> M
    R --> M
```

## 3. Répartition

| Package | Propriétaire | Contenu |
|---|---|---|
| `ui.navigation`, `ui.theme`, `ui.composants` | Isabelle | Routes, navigation, thème, composants communs |
| `ui.accueil`, `ui.lire`, `ui.historique` | Isabelle | Accueil, Lire, Confirmation, Historique + ViewModels |
| `ui.medicaments` | Xuefeng | `MesMedicamentsEcran`, `MesMedicamentsViewModel` |
| `camera`, `lecture`, `voix` | Isabelle | CameraX, ML Kit, vote des numéros, extraction, préparation voix, TTS |
| `data.local` | Xuefeng | Entités Room, DAO, `AppDatabase`, TypeConverter, catégories par défaut |
| `data.remote` | Xuefeng | `SanteCanadaApi`, DTO, configuration JSON, constantes réseau |
| `data.repository` | Xuefeng | `LisMoiRepository`, règle de concordance, cache, `ResultatIdentification` |
| `model` | Les deux | `TypeNumero`, `NumeroTrouve`, `normaliser()` ; modification par PR approuvée |

Diagrammes détaillés par personne :
- [classes-xuefeng.md](classes-xuefeng.md)
- [classes-isabelle.md](classes-isabelle.md)

## 4. Diagramme de classes (vue d'ensemble)

```mermaid
classDiagram
    direction TB

    class TypeNumero["TypeNumero (model)"]
    class NumeroTrouve["NumeroTrouve (model)"]
    class Normaliser["normaliser() (model)"]

    class ProduitDpd["ProduitDpd (remote)"]
    class IngredientDpd["IngredientDpd (remote)"]
    class SanteCanadaApi["SanteCanadaApi"]
    class Categorie["Categorie (local)"]
    class ProduitReference["ProduitReference (local)"]
    class IngredientReference["IngredientReference (local)"]
    class Medicament["Medicament (local)"]
    class Lecture["Lecture (local)"]
    class CategorieDao["CategorieDao"]
    class ProduitReferenceDao["ProduitReferenceDao"]
    class MedicamentDao["MedicamentDao"]
    class LectureDao["LectureDao"]
    class AppDatabase["AppDatabase"]
    class LisMoiRepository["LisMoiRepository"]
    class MedicamentIdentifie["MedicamentIdentifie"]
    class ResultatIdentification["ResultatIdentification (sealed)"]

    class Routes["Routes"]
    class NavGraph["NavGraph"]
    class AccueilEcran["AccueilEcran"]
    class AccueilViewModel["AccueilViewModel"]
    class LireEcran["LireEcran"]
    class ConfirmationEcran["ConfirmationEcran"]
    class LireViewModel["LireViewModel"]
    class HistoriqueEcran["HistoriqueEcran"]
    class HistoriqueViewModel["HistoriqueViewModel"]
    class MesMedicamentsEcran["MesMedicamentsEcran"]
    class MesMedicamentsViewModel["MesMedicamentsViewModel"]
    class AnalyseurEtiquette["AnalyseurEtiquette (camera)"]
    class VoteurNumeros["VoteurNumeros (lecture)"]
    class ExtraireNumeros["extraireNumeros()"]
    class PreparerPourVoix["preparerPourVoix()"]
    class LecteurVocal["LecteurVocal (voix)"]

    AccueilEcran --> AccueilViewModel
    LireEcran --> LireViewModel
    ConfirmationEcran --> LireViewModel
    HistoriqueEcran --> HistoriqueViewModel
    MesMedicamentsEcran --> MesMedicamentsViewModel

    LireViewModel --> LisMoiRepository
    HistoriqueViewModel --> LisMoiRepository
    MesMedicamentsViewModel --> LisMoiRepository

    LisMoiRepository --> SanteCanadaApi
    LisMoiRepository --> ProduitReferenceDao
    LisMoiRepository --> MedicamentDao
    LisMoiRepository --> LectureDao
    LisMoiRepository --> CategorieDao

    AnalyseurEtiquette --> VoteurNumeros
    VoteurNumeros --> NumeroTrouve
    ExtraireNumeros --> NumeroTrouve
    LireViewModel --> LecteurVocal
    HistoriqueViewModel --> LecteurVocal
```

`ResultatIdentification` : `Identifie`, `NumeroInconnu`, `NonConcordant`, `HorsLigneSansCache`, `ErreurReseau`, `ProduitNaturelNonPrisEnCharge`.

## 5. Flux d'appel typique

1. `LireEcran` affiche l'aperçu caméra ; `AnalyseurEtiquette` transmet le texte lu au `VoteurNumeros`.
2. Un numéro confirmé est passé au `LireViewModel`, qui appelle `LisMoiRepository.identifier(numero, texteLu)`.
3. Le repository cherche d'abord le cache Room ; si absent, appelle `SanteCanadaApi` (DPD), puis vérifie nom / ingrédient / concentration avec `normaliser()`.
4. Il renvoie un `ResultatIdentification` ; le ViewModel traduit chaque cas en message écran et vocal.
5. Après confirmation utilisateur, le repository écrit `Medicament` et `Lecture` en Room ; les `Flow` mettent à jour l'historique et la liste « Mes médicaments ».
