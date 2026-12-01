# Maquettes fil de fer — écrans v1

Source draw.io : [wireframes.drawio](wireframes.drawio) · aperçu PNG : ![Maquettes fil de fer](wireframes.png)

Maquettes basse fidélité pour la validation de la navigation et des priorités. Style cible : gros boutons, gros texte, contraste élevé, liste compatible TalkBack.

## 1. Accueil (`AccueilEcran` — Isabelle)

```
┌─────────────────────────────────┐
│         Lis-moi ça               │
│   Lecture vocale des médicaments │
├─────────────────────────────────┤
│                                 │
│   ┌─────────────────────────┐   │
│   │  📷  Lire une étiquette │   │
│   └─────────────────────────┘   │
│                                 │
│   ┌─────────────────────────┐   │
│   │  💊  Mes médicaments     │   │
│   └─────────────────────────┘   │
│                                 │
│   ┌─────────────────────────┐   │
│   │  🕘  Historique          │   │
│   └─────────────────────────┘   │
│                                 │
└─────────────────────────────────┘
```

## 2. Lire (`LireEcran` — Isabelle)

```
┌─────────────────────────────────┐
│ ←  Lire                 [ 🔦 ]   │
│ ┌─────────────────────────────┐ │
│ │                             │ │
│ │       Aperçu caméra         │ │
│ │                             │ │
│ └─────────────────────────────┘ │
│ Numéro détecté : 02354950       │
│                                 │
│ [ Prendre une photo ]           │
│ [ Saisir le numéro ]            │
└─────────────────────────────────┘
```

- Bouton lampe ; analyse en direct ; vote sur 3 images avant d'accepter le numéro.
- Après 15 s sans numéro : message vocal + saisie manuelle.

## 3. Confirmation (`ConfirmationEcran` — Isabelle)

```
┌─────────────────────────────────┐
│ Confirmer le médicament          │
│                                 │
│   Dexilant 30 mg                │
│   Dexlansoprazole               │
│   Posologie : 1 comprimé, matin  │
│                                 │
│   ┌─────────────────────────┐   │
│   │  ✅ Oui, enregistrer     │   │
│   └─────────────────────────┘   │
│   ┌─────────────────────────┐   │
│   │  ❌ Non, réessayer       │   │
│   └─────────────────────────┘   │
└─────────────────────────────────┘
```

- La posologie est confirmée par l'utilisateur avant l'enregistrement.

## 4. Historique (`HistoriqueEcran` — Isabelle)

```
┌─────────────────────────────────┐
│ ←  Historique      [ ☰ Catégorie ]│
│ ┌─────────────────────────────┐ │
│ │ ★ Dexilant 30 mg        10:2│ │
│ │ « C'est Dexilant… »      ▶   │ │
│ └─────────────────────────────┘ │
│ ┌─────────────────────────────┐ │
│ │   Acétaminophène 500 mg 09:1│ │
│ │   Réécoute               ▶  │ │
│ └─────────────────────────────┘ │
│                                 │
│ (Message vide si aucune lecture)│
└─────────────────────────────────┘
```

- Réécoute vocale, favori, filtre par catégorie.

## 5. Mes médicaments (`MesMedicamentsEcran` — Xuefeng)

```
┌─────────────────────────────────┐
│ ←  Mes médicaments              │
│ ┌─────────────────────────────┐ │
│ │ Dexilant 30 mg              │ │
│ │ 1 comprimé matin        ⋯   │ │
│ └─────────────────────────────┘ │
│ ┌─────────────────────────────┐ │
│ │ Acétaminophène 500 mg        │ │
│ │ 2 fois par jour          ⋯  │ │
│ └─────────────────────────────┘ │
│                                 │
│ [ + Ajouter un médicament (scan) ] │
└───────────────────────────────────┘
```

- Détail au choix d'un élément ; action « désactiver un médicament ».
- Le bouton « + Ajouter un médicament » ouvre l'écran `Lire` : un médicament est ajouté en scannant l'étiquette, pas dans un formulaire séparé.
- Réutilise les composants communs (`CarteMedicament`, `ListeAccessible`, `MessageVide`) fournis par Isabelle.

## Navigation

```
Accueil ──▶ Lire ──▶ Confirmation ──▶ Historique
   │              └──────────────────▶ Mes médicaments
   └────────────────────────────────▶ Mes médicaments
```
