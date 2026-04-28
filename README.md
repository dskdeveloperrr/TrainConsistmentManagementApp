# TrainConsistmentManagementApp
## UC4 – Maintain Ordered Bogie Consist (LinkedList Operations)

### Objective

Maintain the physical sequence of train bogies using LinkedList to support positional insertion and efficient removal from both ends of the consist.

---

### Features

- Creates ordered train consist
- Inserts bogies at specific positions
- Removes first and last bogies
- Preserves train formation order
- Demonstrates node-based collection behavior

---

### Concepts Used

| Concept | Purpose |
|--------|---------|
| LinkedList | Maintains ordered train structure |
| add() | Adds bogies sequentially |
| add(index, element) | Inserts bogie at position |
| removeFirst() | Removes head bogie |
| removeLast() | Removes tail bogie |
| Node-based storage | Enables efficient insertion/removal |

---

### Example Operations

Initial consist:

```
[Engine, Sleeper, AC, Cargo, Guard]
```

Insert Pantry Car:

```
[Engine, Sleeper, Pantry Car, AC, Cargo, Guard]
```

Remove first & last bogie:

```
[Sleeper, Pantry Car, AC, Cargo]
```

---

### Benefits

- Models real-world train chaining behavior
- Demonstrates positional insertion efficiency
- Shows advantage of LinkedList over ArrayList
- Introduces node-based data structures
