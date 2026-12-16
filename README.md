# MMA Central

## Project overview

MMA Central is a console based app for MMA fighters.

You can register as a fighter, find best suited opponents, search past fights, log a fight result.


## Installation

1. Make sure you have a JDK and javac installed
2. Clone the repo into a folder.
3. Compile the application:

   ```sh
   javac -d out -sourcepath src src/Main.java
   ```


## How to use

Start the application from the folder:

```sh
java -cp out Main
```

Enter your details then choose a menu option

- 1  Search registered fighters by name, stance or style. 
- 2  Find the best suited opponent
- 3  Join a gym using its ID. 
- 4  Record an opponent, winner and how it was decided (KO, TKO, Submission, Decision). 
- 5  Search fight records by either fighters name
- 0  Exit the app. 

