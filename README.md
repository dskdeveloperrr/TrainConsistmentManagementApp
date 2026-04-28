# TrainConsistmentManagementApp
## UC3 – Track Unique Bogie IDs (HashSet)

### Objective

Ensure duplicate bogie IDs are not added to the train consist by using the HashSet collection.

---

### Features

- Stores bogie IDs dynamically
- Prevents duplicate entries automatically
- Displays unique bogie identifiers
- Demonstrates Set-based validation logic

---

### Concepts Used

| Concept | Purpose |
|--------|---------|
| Set Interface | Stores unique values only |
| HashSet | Fast uniqueness enforcement |
| add() | Insert bogie IDs |
| Automatic Deduplication | Removes duplicates internally |
| Unordered Storage | No index-based ordering |

---

### Example Operation

Inserted IDs:

```
BG101
BG102
BG103
BG104
BG101 (duplicate)
BG102 (duplicate)
```

Output:

```
[BG104, BG103, BG102, BG101]
```

Duplicates removed automatically.

---

### Benefits

- Prevents duplicate bogie registration
- Enforces real railway safety constraints
- Demonstrates correct usage of Set vs List
- Introduces hashing-based collections