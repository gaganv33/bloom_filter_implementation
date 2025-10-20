package bloom_filter;

import config.Configuration;
import data.ConfigDTO;
import hash_function.Hashing;

import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class BloomFilter {
    private final Configuration configuration;
    private final Hashing hashing;
    private byte[] table;
    private int total_elements = 0;
    /*
        Simulating a database to store the records in the database. We can use this records to create a hash table
        with increased size
     */
    private final HashSet<String> database;

    public BloomFilter(double FALSE_POSITIVE_RATE) throws NoSuchAlgorithmException {
        configuration = new Configuration(FALSE_POSITIVE_RATE);
        hashing = new Hashing();
        database = new HashSet<>();
        createHashTable();
    }

    private void createHashTable() {
        ConfigDTO configDTO = configuration.getConfigData();
        table = new byte[configDTO.m];
        Arrays.fill(table, (byte) 0);
        updateHashTable();
    }

    private void updateHashTable() {
        ConfigDTO configDTO = configuration.getConfigData();
        for(var record : database) {
            insertElement(record, configDTO);
        }
    }

    private void insertElement(String key, ConfigDTO configDTO) {
        List<Integer> indices = hashing.getIndices(key, configDTO.m, configDTO.k);
        for(var y : indices) {
            table[y] = 1;
        }
    }

    public void addElement(String key) {
        if(configuration.checkIfFalsePositiveRateExceeded(total_elements)) {
            System.out.printf("[%s]: Increasing the size of the bit array\n", this.getClass().getName());
            configuration.incrementNoOfElementsInserted();
            createHashTable();
        }
        insertElement(key, configuration.getConfigData());
        total_elements += 1;
        database.add(key);
        System.out.printf("[%s]: Element added to the bit array\n", this.getClass().getName());
    }

    public boolean isDataViewed(String key) {
        ConfigDTO configDTO = configuration.getConfigData();
        List<Integer> indices = hashing.getIndices(key, configDTO.m, configDTO.k);
        for(var index : indices) {
            if(table[index] == 1) {
                return true;
            }
        }
        return false;
    }
}
