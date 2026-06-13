# 🎮 AI Tic-Tac-Toe

An intelligent Tic-Tac-Toe game developed in **Java Swing** featuring both **Single Player** and **Multiplayer** modes. The Single Player mode uses the **Minimax Algorithm enhanced with Alpha-Beta Pruning**, enabling the AI Bot to make optimal decisions and never lose a game.

---

## 📌 Project Overview

This project implements the classic Tic-Tac-Toe game with an intelligent AI opponent. The AI evaluates all possible future game states using the Minimax algorithm and optimizes the search process using Alpha-Beta Pruning.

The result is an unbeatable bot that will either:

- ✅ Win when possible
- ✅ Force a Draw otherwise
- ❌ Never Lose

---

## ✨ Features

### 🎯 Game Modes
- Single Player (Human vs AI)
- Multiplayer (Human vs Human)

### 🤖 Intelligent AI
- Minimax Algorithm
- Alpha-Beta Pruning
- Optimal move selection
- Unbeatable gameplay

### 🖥️ Graphical User Interface
- Developed using Java Swing
- Interactive game board
- Real-time move updates
- Winner and Draw detection

---

## 🧠 AI Strategy

### Minimax Algorithm

The Minimax algorithm explores all possible game states and chooses the move that maximizes the AI's chances of winning while minimizing the opponent's chances.

### Alpha-Beta Pruning

Alpha-Beta Pruning improves the efficiency of Minimax by eliminating branches that cannot influence the final decision.

Benefits:
- Faster decision-making
- Reduced search space
- Same optimal result as standard Minimax

---

## 🛠️ Technologies Used

- Java
- Java Swing
- Object-Oriented Programming (OOP)
- Minimax Algorithm
- Alpha-Beta Pruning

---

## 📂 Project Structure

```text
TicTacToeProject/
│
├── TicTacToe.java
└── README.md
```

---

## 🚀 How to Run

### Clone Repository

```bash
git clone https://github.com/Shireen6/Tic-Tac-Toe.git
```

### Navigate to Project Folder

```bash
cd Tic-Tac-Toe
```

### Compile

```bash
javac TicTacToe.java
```

### Run

```bash
java TicTacToe
```

---

## 🎮 Gameplay Rules

- Player X starts first.
- Players take turns marking spaces in a 3×3 grid.
- The first player to align three marks horizontally, vertically, or diagonally wins.
- If all spaces are filled without a winner, the game ends in a draw.

---

## 📈 Time Complexity

### Minimax

```
O(b^d)
```

### Alpha-Beta Pruning

```
O(b^(d/2))
```

Where:
- b = branching factor
- d = depth of game tree

---

## 🎓 Learning Outcomes

Through this project, the following concepts were implemented and explored:

- Artificial Intelligence in Games
- Game Tree Search
- Minimax Algorithm
- Alpha-Beta Pruning
- Java Swing GUI Development
- Event Handling in Java
- Object-Oriented Programming

