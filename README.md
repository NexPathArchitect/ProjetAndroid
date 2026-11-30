# Lis-moi ça — Assistant de lecture vocal pour aînés malvoyants

Application Android qui lit à voix haute les étiquettes de médicaments et de compléments alimentaires à partir de la caméra, conserve l'historique des lectures, suit les médicaments et envoie des rappels de prise.

**Équipe :** Isabelle Easton · Xuefeng Hu

## Public cible

Personnes âgées malvoyantes et leur famille aidante.

## Fonctionnalités principales

- Lecture vocale des étiquettes (OCR hors ligne) et historique réécoutable, classé par catégorie et en favoris.
- Reconnaissance du médicament par DIN via l'API DPD de Santé Canada : nom, fabricant, ingrédient actif et dose.
- Rappels de prise avec bouton « Pris » ; avertissement en cas de double dose.
- Accessibilité : gros boutons, compatibilité TalkBack ; commandes vocales envisagées en option.

## Technologies

Kotlin, Jetpack Compose, CameraX, ML Kit (OCR et code-barres), Text-to-Speech, Room, WorkManager, Retrofit, Flow/StateFlow, API DPD de Santé Canada. Injection de dépendances simple via `AppContainer` (pas de Hilt).

## État du projet

Tests de faisabilité terminés ; plan de travail des semaines 1 à 3 validé. Le code de l'application est à développer.

## Documentation

| Fichier | Description |
|---|---|
| [`docs/proposition-lis-moi-ca.md`](docs/proposition-lis-moi-ca.md) | Proposition de projet : objectif, fonctionnalités, public cible et technologies. |
| [`docs/resume-faisabilite-lis-moi-ca.md`](docs/resume-faisabilite-lis-moi-ca.md) | Résumé de faisabilité : verdict, périmètre v1, risques et mesures, plan de 6 semaines. |
| [`docs/plan-travail-s1-s3-lis-moi-ca.md`](docs/plan-travail-s1-s3-lis-moi-ca.md) | Plan de travail S1–S3 : répartition des rôles, contrat entre les couches, règles GitHub, stratégie de tests et calendrier. |
| [`docs/uml/architecture.md`](docs/uml/architecture.md) | Architecture générale en couches/MVVM et vue d'ensemble des classes. |
| [`docs/uml/er-diagram.md`](docs/uml/er-diagram.md) | Diagramme ER des tables Room, contraintes de suppression et index. |
| [`docs/uml/classes-xuefeng.md`](docs/uml/classes-xuefeng.md) | Diagramme de classes : couche données et écran Mes médicaments (Xuefeng). |
| [`docs/uml/classes-isabelle.md`](docs/uml/classes-isabelle.md) | Diagramme de classes : écrans, caméra, lecture et voix (Isabelle). |
| [`docs/maquettes/wireframes.md`](docs/maquettes/wireframes.md) | Maquettes fil de fer des cinq écrans. |
| [`docs/rapport-faisabilite-lis-moi-ca.md`](docs/rapport-faisabilite-lis-moi-ca.md) | Rapport de faisabilité : tests ML Kit (direct et photo), API DPD et LNHPD, synthèse vocale, défis et solutions. |
| [`docs/rapport-test-preliminaire-lis-moi-ca.md`](docs/rapport-test-preliminaire-lis-moi-ca.md) | Rapport de test préliminaire : lectures d'étiquettes, requêtes API, contraintes de conception, verdict préliminaire et mesures prévues. |

## Structure du dépôt (à venir)

- `app/` — code source de l'application Android (à développer)
- `docs/` — proposition, résumé de faisabilité, plan de travail et rapports de test
