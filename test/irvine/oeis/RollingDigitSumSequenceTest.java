package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the digit window and its period using explicit decimal strings.
 * @author Gregory Morse
 */
public class RollingDigitSumSequenceTest extends TestCase {

  public void testPeriod() {
    for (int n = 1; n <= 8; ++n) {
      for (int seed = 1; seed <= 9; ++seed) {
        final Sequence seq = new RollingDigitSumSequence(n, seed);
        String digits = "";
        for (int i = 1; i <= n; ++i) {
          digits += seq.next();
        }
        assertEquals("0".repeat(n - 1) + seed, digits);
        final Map<String, Integer> seen = new HashMap<>();
        while (!seen.containsKey(digits)) {
          seen.put(digits, seen.size());
          final int sum = digits.chars().sum() - n * '0';
          assertEquals(Z.valueOf(sum), seq.next());
          digits += sum;
          digits = digits.substring(digits.length() - n);
        }
        assertEquals(Z.valueOf(seen.size() - seen.get(digits)), RollingDigitSumSequence.period(n, seed));
      }
    }
  }
}
