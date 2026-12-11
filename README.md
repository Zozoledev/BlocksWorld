# 🧱 BlocksWorld : une mini-bibliothèque d'IA symbolique en Java

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Université de Caen](https://img.shields.io/badge/Université%20de%20Caen-L3%20Informatique-0b5394)
![UE](https://img.shields.io/badge/UE-Aide%20à%20la%20décision%20et%20IA-6aa84f)

![DEMO](demo.gif)

Projet réalisé en binôme dans le cadre de l'UE **Aide à la décision et intelligence artificielle** (L3 Informatique, Université de Caen).

Le projet construit une petite bibliothèque d'IA symbolique en Java, puis l'applique au **monde des blocs**. Un même problème est traité de trois façons :

| Angle | Question posée | Outils |
|---|---|---|
| 🔒 **Contraintes** | Quelle *configuration* de blocs est valide ? | Backtrack, cohérence d'arc, MAC |
| 🗺️ **Planification** | Quelle *suite de déplacements* mène au but ? | DFS, BFS, Dijkstra, A* |
| ⛏️ **Fouille de données** | Quelles *régularités* observe-t-on dans les états ? | Apriori, règles d'association |

Les outils sont **génériques** : aucun algorithme ne « sait » ce qu'est un bloc. Tout passe par des variables, des contraintes, des actions et des buts.

---

## 📚 Sommaire

- [Architecture](#-architecture)
- [Le monde des blocs](#-le-monde-des-blocs)
- [Fonctionnalités](#-fonctionnalités)
- [Compilation et exécution](#-compilation-et-exécution)
- [Démos](#-démos)
- [Résultats](#-résultats)
- [Structure du dépôt](#-structure-du-dépôt)
- [Auteurs](#-auteurs)

---

## 🏗️ Architecture

Quatre couches génériques, plus l'application au monde des blocs :

| Package | Rôle | Classes principales |
|---|---|---|
| `modelling` | Représenter variables, domaines et contraintes | `Variable`, `BooleanVariable`, `Constraint`, `DifferenceConstraint`, `Implication`, `UnaryConstraint` |
| `cp` | Résoudre des CSP | `Solver`, `BacktrackSolver`, `ArcConsistency`, `MACSolver`, `HeuristicMACSolver` |
| `planning` | Trouver une suite d'actions vers un but | `Action`, `BasicAction`, `Goal`, `BasicGoal`, `Planner`, `DFSPlanner`, `BFSPlanner`, `DijkstraPlanner`, `AStarPlanner`, `Heuristic` |
| `datamining` | Extraire motifs fréquents et règles | `BooleanDatabase`, `Itemset`, `Apriori`, `AssociationRule`, `BruteForceAssociationRuleMiner` |
| `blocksworld` | Appliquer le tout au monde des blocs | `BlocksWorld`, `BlocksWorldVariables`, `BlocksWorldActions`, `RegularConfiguration`, `IncreasingConfiguration`, heuristiques, `Demo*` |

**Choix de conception communs**

- Un état (ou instanciation) est une `Map<Variable, Object>`.
- Une base de données booléenne est une liste de `Set<BooleanVariable>` (les variables vraies de chaque état).
- `equals` / `hashCode` d'une `Variable` ne dépendent que de son **nom**, car les variables servent de clés dans les `Map`.
- `successor` crée toujours un **nouvel état** : les états sont utilisés comme clés dans les ensembles de visités et les tables de parents, donc on ne les modifie jamais.

---

## 🧩 Le monde des blocs

Pour `n` blocs et `m` piles, l'état est décrit par :

- `on_b` : la position du bloc `b`. Une valeur `≥ 0` signifie « posé sur ce bloc », une valeur `−(p+1)` signifie « sur la table, dans la pile `p` ».
- `fixed_b` (booléen) : vrai si `b` est indéplaçable, c'est-à-dire sous un autre bloc.
- `free_p` (booléen) : vrai si la pile `p` est vide.

### Contraintes

- **Contraintes de base** : deux blocs ne sont jamais au même endroit, et poser `b` sur `b'` rend `b'` fixe (idem pour les piles occupées).
- **Configuration croissante** : un bloc n'est posé que sur un bloc de numéro plus petit, donc aucun cycle possible.
- **Configuration régulière** : l'écart entre blocs consécutifs d'une pile est constant.

Les contraintes de base seules laissent passer des cycles (1 sur 2, 2 sur 3, 3 sur 1), d'où les deux configurations supplémentaires.

### Actions (coût 1)

| Type | Déplacement |
|---|---|
| 1 | d'un bloc vers un autre bloc |
| 2 | d'un bloc vers une pile vide |
| 3 | du bas d'une pile vers un bloc |
| 4 | d'une pile vers une autre pile vide |

Nombre d'actions : `n(n−1)(n−2) + n(n−1)m + mn(n−1) + nm(m−1)`, soit **210** pour (5 blocs, 3 piles) et **16 240** pour (20, 10).

### Heuristiques admissibles (pour A*)

- **`MisplacedBlocksHeuristic`** : nombre de blocs dont la position diffère de celle du but.
- **`SupportedBlocksHeuristic`** : un bloc n'est « bien placé » que si son support l'est aussi (récursif). Plus informative, toujours admissible.

---

## ✨ Fonctionnalités

### Résolution de CSP

- **Backtrack** : test de cohérence à chaque affectation partielle, abandon de la branche dès qu'une contrainte est violée.
- **Cohérence d'arc (AC1)** : cohérence de nœud, `revise` et point fixe sur tous les couples de variables.
- **MAC** (Maintaining Arc Consistency) : AC1 à chaque nœud de l'arbre de recherche pour détecter les impasses tôt.
- **HeuristicMAC** : choix de la variable (plus petit domaine, ou plus contrainte) et ordre des valeurs (aléatoire) configurables.

### Planification

| Algorithme | Garantie |
|---|---|
| DFS | Trouve un plan s'il existe, sans garantie de longueur |
| BFS | Plan avec le moins d'actions |
| Dijkstra | Plan de coût minimal |
| A* | Coût minimal si l'heuristique est admissible, avec moins de nœuds explorés |

Des sondes (`activateNodeCount`, `getNodeCount`) comptent les nœuds explorés pour comparer les planificateurs.

### Fouille de données

- **Apriori** : motifs fréquents niveau par niveau, élagage grâce à l'antimonotonie (si `X ⊆ Y` alors `fréq(X) ≥ fréq(Y)`).
- **Règles d'association** `P → C` : fréquence `fréq(P ∪ C)`, confiance `fréq(P ∪ C) / fréq(P)`.
- **Propositionnalisation** du monde des blocs : un état devient un ensemble de variables booléennes (`on_b_b'`, `ontable_b_p`, `fixed_b`, `free_p`), soit 55 variables pour 5 blocs et 5 piles.

### Visualisation

Une vue Swing affiche un état et rejoue un plan calculé par un planificateur.

---

## 🚀 Compilation et exécution

**Prérequis** : Java (JDK) et les trois archives fournies avec le sujet, à placer à la racine du projet : `tests.jar`, `bwgenerator.jar`, `blocksworld.jar`.

Depuis la racine du projet :

```bash
# Compilation
javac -cp "tests.jar:bwgenerator.jar:blocksworld.jar" -d bin $(find src -name "*.java")

# Exécution des démos
java -cp "bin:tests.jar:bwgenerator.jar:blocksworld.jar" blocksworld.DemoConstraint
java -cp "bin:tests.jar:bwgenerator.jar:blocksworld.jar" blocksworld.DemoPlanning
java -cp "bin:tests.jar:bwgenerator.jar:blocksworld.jar" blocksworld.DemoCSP
java -cp "bin:tests.jar:bwgenerator.jar:blocksworld.jar" blocksworld.DemoDataMining
```

> Sous Windows, remplace les `:` du classpath par des `;`.

---

## 🎮 Démos

| Classe | Ce qu'elle montre |
|---|---|
| `DemoConstraint` | Teste 4 configurations écrites à la main contre les contraintes régulière et croissante |
| `DemoPlanning` | 5 blocs, 3 piles : `[0,1,2],[3,4],[]` → `[4,3,2],[1,0],[]`, résolu par DFS, BFS, Dijkstra et deux A*. Affiche temps, nœuds explorés et plan |
| `DemoCSP` | Résout les CSP « régulière », « croissante » et « les deux » avec Backtrack, MAC et deux HeuristicMAC |
| `DemoDataMining` | Base de 10 000 états, Apriori à fréquence 2/3, règles à confiance 95/100 |

---

## 📊 Résultats

> ✏️ **À compléter avec ta sortie d'exécution** avant de pousser.

### Planification (5 blocs, 3 piles)

| Algorithme | Temps (ms) | Nœuds explorés | Longueur du plan |
|---|---|---|---|
| DFS | | | |
| BFS | | | |
| Dijkstra | | | |
| A* (Misplaced) | | | |
| A* (Supported) | | | |

### Fouille de données (10 000 états)

| Mesure | Valeur |
|---|---|
| Motifs fréquents (fréquence 2/3) | |
| Règles d'association (confiance 95/100) | |

---

## 🗂️ Structure du dépôt

```
.
├── src/
│   ├── modelling/
│   ├── cp/
│   ├── planning/
│   ├── datamining/
│   └── blocksworld/
├── bin/                  # classes compilées (non versionné)
├── tests.jar
├── bwgenerator.jar
├── blocksworld.jar
└── README.md
```

---

## 👥 Auteurs

- Jules Renouf, L3 Informatique, Université de Caen
- Enzo Mottier, L3 Informatique, Université de Caen

Projet réalisé dans le cadre de l'UE Aide à la décision et intelligence artificielle, d'après les énoncés de TP et le cours de A. Ouali.
