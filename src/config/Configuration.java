package config;

import data.ConfigDTO;

public class Configuration {
    private final double FALSE_POSITIVE_RATE;
    private int n = 10;
    private int m;
    private int k;

    public Configuration(double FALSE_POSITIVE_RATE) {
        this.FALSE_POSITIVE_RATE = FALSE_POSITIVE_RATE;
        updateParameters();
    }

    public void updateParameters() {
        updateSizeOfBitArray();
        updateNoOfHashFunctions();
    }

    private void updateSizeOfBitArray() {
        m = - (int) ((n * Math.log(FALSE_POSITIVE_RATE)) / (double) Math.pow(Math.log(2), 2));
        System.out.printf("[%s] The new size of the bit array: %d\n", this.getClass(), m);
    }

    private void updateNoOfHashFunctions() {
        k = (int) (((double) m / n) * Math.log(2));
        System.out.printf("[%s] The new no of hash functions to be used: %d\n", this.getClass().getName(), k);
    }

    public ConfigDTO getConfigData() {
        return new ConfigDTO(FALSE_POSITIVE_RATE, n, m, k);
    }

    public void incrementNoOfElementsInserted() {
        n = n * 10;
        System.out.printf("[%s] The new no. of elements expected to insert: %d\n", this.getClass().getName(), n);
        updateParameters();
    }

    public boolean checkIfFalsePositiveRateExceeded(int new_n) {
        double new_p = Math.pow(1 - Math.pow(1 - ((double) 1 / m), k * new_n), k);
        System.out.printf("[%s] The new false positive rate is: %f, the limit false positive rate is: %f\n", this.getClass().getName(), new_p, FALSE_POSITIVE_RATE);
        return new_p > FALSE_POSITIVE_RATE;
    }
}
