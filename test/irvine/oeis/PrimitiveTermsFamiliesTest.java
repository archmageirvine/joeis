package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a335.A335869;
import junit.framework.TestCase;

/**
 * Validate primitive left-factorial nondivisors by finite modular replay.
 * @author Gregory Morse
 */
public class PrimitiveTermsFamiliesTest extends TestCase {

  private static boolean nondivisor(final int n) {
    long factorial = 1;
    long sum = 0;
    for (int k = 1; k <= n; ++k) {
      sum = (sum + factorial) % n;
      if (sum == 0) {
        return false;
      }
      factorial = factorial * k % n;
    }
    return true;
  }

  public void testPrimitiveLeftFactorialNondivisors() {
    final Sequence seq = new A335869();
    final boolean[] nondivisors = new boolean[700];
    for (int k = 1; k < nondivisors.length; ++k) {
      nondivisors[k] = nondivisor(k);
      if (nondivisors[k]) {
        boolean primitive = true;
        for (int d = 1; d < k; ++d) {
          if (k % d == 0 && nondivisors[d]) {
            primitive = false;
            break;
          }
        }
        if (primitive) {
          assertEquals(Z.valueOf(k), seq.next());
        }
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(nondivisors.length)) >= 0);
  }
}
