# Union

If we want to use the same user-defined data type, such as structures, in several different places, we may have a constraint where only one data member can be used at a time.

**What would we do immediately?**

We might copy and paste the entire block of code every time we need it. To avoid this repetition and improve efficiency, **unions** are introduced.

## Practical Example

Consider a situation where you are creating a bank account. You may be asked to provide the address of another person for safety purposes.

There can be two possibilities:

- If you are below 10 years of age, you should provide your parent's address.
- If you are married, you should provide your spouse's address.

The main condition here is that both members cannot be used simultaneously. For example, a person below 10 years of age cannot be married at the same time.

This illustrates the concept of a union, where only one member is considered active at a time.

## Classical Example – 8088 Registers

In the 8088 processor, there are four main 16-bit general-purpose registers:

- A
- B
- C
- D

Each of these registers is 16 bits wide. However, they can be accessed in two different ways:

**1. As a single 16-bit register:**
- AX
- BX
- CX
- DX

**2. As two separate 8-bit registers:**
- AH, AL
- BH, BL
- CH, CL
- DH, DL

Here, each 16-bit register can be accessed as either one 16-bit register or two 8-bit registers.

<img width="566" height="684" alt="image" src="https://github.com/user-attachments/assets/517fcb10-73b6-4c59-a140-fce1b0ab8d6d" />


The same register storage is shared between these two representations. Therefore, they cannot be treated as independent storage locations simultaneously.

This is how the concept of 8088 registers is connected to the concept of a **union**.
