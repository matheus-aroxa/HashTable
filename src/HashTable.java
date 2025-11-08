public class HashTable {
    int size = 0;
    Node[] data;

    //instancia uma tabela hash com um tamanho especifico
    public HashTable(int tableSize) {
        this.data = new Node[tableSize];
    }

    //faz o hash da chave e retorna o indice
    private static int hash(HashTable hashTable, String key) {

        //essa função hash é horrivel pois tem muitas colisões, está sendo usada apenas por simplicidade
       return key.length() % hashTable.data.length;
    }

    //insere o item na tabela
    public static void insert(HashTable hashTable, String key, int value) {
        if(hashTable.size == hashTable.data.length) {
            System.out.println("Não é possível inserir o valor, pois a tabela hash está cheia!");
            return;
        }

        hashTable.data[hash(hashTable, key)] = new Node(value);
        hashTable.size++;
    }

    //printa o conteudo da tabela no terminal
    public static void print(HashTable hashTable) {
        for (int i = 0; i < hashTable.data.length; i++) {
            System.out.print(hashTable.data[i] + " ");
        }

        System.out.println(); //pula uma linha para melhor legibilidade no cli
    }

    //retorna o valor na posição da tabela associada a chave
    public static Node get(HashTable hashTable, String key) {
        return hashTable.data[hash(hashTable, key)];
    }

    public static void delete(HashTable hashTable, String key) {
        if(get(hashTable, key) == null) {
            System.out.println("Impossível realizar remoção, pois não há um valor associado a esta chave na estrutura!");
            return;
        }

        hashTable.data[hash(hashTable, key)] = null;
        hashTable.size--;
    }
}
