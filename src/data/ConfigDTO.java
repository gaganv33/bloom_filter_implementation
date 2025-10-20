package data;

public class ConfigDTO {
    public double FALSE_POSITIVE_RATE;
    public int n;
    public int m;
    public int k;

    public ConfigDTO(double FALSE_POSITIVE_RATE, int n, int m, int k) {
        this.FALSE_POSITIVE_RATE = FALSE_POSITIVE_RATE;
        this.n = n;
        this.m = m;
        this.k = k;
    }
}
