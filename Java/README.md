# Core Java

My practice code for Core Java (Used Java 25).

I used plants to demonstrate the concepts. `Plant` is the class, and Tulsi and Cactus are objects. 
Each has its own water level (state), and we can water it (behavior).

I reused the same idea in other topics:
- Rose and Cactus for OOP
- Stopping negative water for exceptions
- Storing and sorting plants for collections
- Saving a plant in MySQL for JDBC

The file names tell the topic.

To run:

    javac Plant.java ClassObjectDemo.java
    java ClassObjectDemo

JdbcDemo also needs MySQL (a `garden` database with a `plants` table) and MySQL Connector/J.