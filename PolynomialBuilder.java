import org.json.*;
//import org.json.JSONTokener;

import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PolynomialBuilder {
    public static void main(String[] args) throws Exception {
        System.out.println("Testcase 1 Constant Term: " + constantTerm("testcase1.json"));
        System.out.println("Testcase 2 Constant Term: " + constantTerm("testcase2.json"));
    }

    public static String constantTerm(String filePath) throws Exception {
        InputStream is = new FileInputStream(filePath);
        JSONObject json = new JSONObject(new JSONTokener(is));

        int k = json.getJSONObject("keys").getInt("k");

        List<BigInteger> roots = new ArrayList<>();
        Iterator<String> keys = json.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            if (!key.equals("keys")) {
                JSONObject obj = json.getJSONObject(key);
                int base = Integer.parseInt(obj.getString("base"));
                String value = obj.getString("value");
                BigInteger root = new BigInteger(value, base);
                roots.add(root);
            }
        }

        BigInteger product = BigInteger.ONE;
        for (int i = 0; i < k; i++) {
            product = product.multiply(roots.get(i));
        }

        if (k % 2 == 1) product = product.negate();

        return product.toString();
    }
}
