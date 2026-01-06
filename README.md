# Computer Engineering 2nd Year OOP Project - Adventure Game-Text Base

This project is a text-based Role-Playing Game (RPG) developed using the Java programming language as part of the **Object-Oriented Programming (OOP)** course.

The main goal of the project is to apply fundamental software principles such as Inheritance, Encapsulation, Polymorphism, and Abstraction in a real-world scenario.

## 🎮 Game Plot
The player controls a hero stranded on a dark and foggy island. The goal is to explore different areas of the island, fight monsters, collect loot (money and items), level up, and ultimately defeat the monster named **Dragon** in the **Mine** area to save the island.

## 🚀 Features
* **Character Selection:** The player can choose one of three classes (Samurai, Archer, Knight) with different damage and health values.
* **Inventory System:** Weapons and Armor purchased from the shop are added to the inventory. Weapons increase damage, while armor blocks incoming damage.
* **Level System:** Players level up with XP (Experience Points) gained from defeating monsters. At each level, health is restored, and maximum health and damage power increase.
* **Dynamic Combat Mechanics:** Turn-based combat system. The chance to strike first is 50-50.
* **File I/O System:** When the game ends (Victory or Death), the player's statistics and history are saved to the `game_results.txt` file.
* **Boss Battle:** The final battle against the Dragon takes place in CoalMine, a special area required to complete the game.

## 🛠 Technologies Used and OOP Principles
* **Language:** Java (JDK 17+)
* **IDE:** IntelliJ IDEA / Eclipse
* **Encapsulation:** All character data is kept `private`, with access provided via `Getter/Setter`.
* **Inheritance:** All characters are derived from the `GameChar` class, all locations from the `Location` class, and all items from the `Item` class.
* **Polymorphism:** Location behaviors (`onLocation`) are overridden to ensure each area functions differently.
* **Abstraction & Interfaces:** Class dependencies are reduced using the `IDamageable`, `ILootable`, and `IExperience` interfaces.

## 📂 Class Structure
* **Game Logic:** `Game.java`, `BattleManager.java`
* **Characters:** `Player`, `Enemy` (Zombie, Vampire, Witch, Dragon)
* **Locations:** `SafeHouse`, `ToolStore`, `BattleLoc` (Cave, Forest, River, CoalMine)
* **Items:** `Weapon`, `Armor`, `Inventory`
* **Utils:** `FileIO` (File operations)

## ▶️ How to Run?
1.  Download or clone the project to your computer.
2.  Open the project in your Java IDE (IntelliJ or Eclipse).
3.  Find the `Main.java` file and run it (`Run`).

---
**Course:** Object-Oriented Programming (OOP)
