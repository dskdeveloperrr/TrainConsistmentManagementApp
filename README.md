# TrainConsistmentManagementApp
## UC2 – Add Passenger Bogies to Train (ArrayList Operations)

### Objective

Allow dynamic insertion, deletion, and verification of passenger bogies using ArrayList operations to simulate real-world train consist management.

---

### Features

- Adds passenger bogies dynamically
- Removes selected bogies
- Checks bogie availability
- Displays final passenger consist
- Demonstrates CRUD operations using ArrayList

---

### Concepts Used

| Concept | Purpose |
|--------|---------|
| ArrayList | Dynamic collection storage |
| add() | Insert bogies |
| remove() | Delete bogies |
| contains() | Check existence |
| List Interface | Collection abstraction |
| CRUD Operations | Manage consist data dynamically |

---

### Operations Demonstrated

**CREATE**

```
Sleeper
AC Chair
First Class
```

**DELETE**

```
Removed AC Chair
```

**READ**

```
Contains Sleeper? true
```

---

### Sample Output

```
Passenger Bogies : [Sleeper, AC Chair, First Class]

After Removing 'AC Chair':
Passenger Bogies : [Sleeper, First Class]

Contains Sleeper? : true
```

---

### Benefits

- Demonstrates real-world list manipulation
- Introduces dynamic collections
- Shows insertion-order preservation
- Simulates attaching/detaching bogies