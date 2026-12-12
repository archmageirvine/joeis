package irvine.oeis.a065;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the search for the next term with the same prime support.
 * @author Gregory Morse
 */
public class SamePrimeSupportSuccessorTest extends TestCase {

  public void testBruteForce() {
    final A065642 seq = new A065642();
    assertEquals(Z.ONE, seq.next());
    for (int n = 2; n <= 300; ++n) {
      final Z[] want = Jaguar.factor(n).toZArray();
      long k = n;
      do {
        ++k;
      } while (!Arrays.equals(want, Jaguar.factor(k).toZArray()));
      assertEquals(Z.valueOf(k), seq.next());
    }
  }
}
