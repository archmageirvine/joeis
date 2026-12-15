package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class TrueAlreadySequenceTest extends TestCase {

  public void testLeast() {
    for (int b = 2; b <= 10; ++b) {
      final TrueAlreadySequence seq = new TrueAlreadySequence(b);
      final int[] counts = new int[b];
      for (int k = 0; k < 100; ++k) {
        int n = 0;
        while (counts[n % b] != n / b) {
          ++n;
        }
        assertEquals(Z.valueOf(n), seq.next());
        do {
          ++counts[n % b];
          n /= b;
        } while (n != 0);
      }
    }
  }
}
