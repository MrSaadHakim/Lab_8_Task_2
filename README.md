# Lab 8 Task 2 – Interfaces and Multi-Level Inheritance

This program builds on the previous lab and adds interfaces to a multi-level class hierarchy.

The main abstract class **Animal** defines basic info for all animals:
- name
- age
- weight
- and abstract methods `eat()` and `getVoice()`

### Class hierarchy
- **Animal**
    - → **Mammal** → **Dog**
    - → **Bird** → **Pigeon**
    - → **Fish** → **Blowfish**

### Added interfaces
- **AnimalBehavior** → adds the `sleep()` method
- **AnimalMove** → adds a `move()` method (default, but overridden by each animal)
- **AnimalName** → has a static `name()` method to print each animal’s name

---

**Author:** Saad Hakim  
**Student ID:** 61551  
**Group:** 7
