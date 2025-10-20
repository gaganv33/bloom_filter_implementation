package hash_function;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class Hashing {
    private final MessageDigest sha256;
    private final MessageDigest md5;;

    public Hashing() throws NoSuchAlgorithmException {
        sha256 = MessageDigest.getInstance("SHA-256");
        md5 = MessageDigest.getInstance("MD5");
    }

    public List<Integer> getIndices(String key, int m, int k) {
        byte[] sha256_byte = sha256.digest(key.getBytes(StandardCharsets.UTF_8));
        byte[] md5_byte = md5.digest(key.getBytes(StandardCharsets.UTF_8));

        BigInteger h1 = new BigInteger(1, sha256_byte);
        BigInteger h2 = new BigInteger(1, md5_byte);

        List<Integer> indices = new ArrayList<>();
        for(int i = 0; i < k; i++) {
            BigInteger combined = h1.add(BigInteger.valueOf(i).multiply(h2));
            int index = combined.mod(BigInteger.valueOf(m)).intValue();
            indices.add(index);
        }
        return indices;
    }
}
