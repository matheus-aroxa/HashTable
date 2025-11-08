public class Main {

    static void main() {
        HashTable hashTable = new HashTable(4);

        HashTable.insert(hashTable, "bolsonaro", 10);
        HashTable.print(hashTable);
        System.out.println(HashTable.get(hashTable, "bolsonaro"));
        HashTable.delete(hashTable, "bolsonaro");
        HashTable.print(hashTable);
    }
}
