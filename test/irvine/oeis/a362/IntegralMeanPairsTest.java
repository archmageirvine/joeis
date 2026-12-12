package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests integer harmonic and geometric mean counts against direct enumeration.
 * @author Gregory Morse
 */
public class IntegralMeanPairsTest extends TestCase {

  public void testPairs() {
    final Sequence h = new A362931();
    final Sequence h2 = new A362931();
    final Sequence g = A362931.geometricMeanCount();
    long harmonic = 0;
    long geometric = 0;
    for (int n = 1; n <= 120; ++n) {
      ++harmonic;
      ++geometric;
      for (int j = 1; j < n; ++j) {
        final int root = (int) Math.sqrt(j * n);
        if (root * root == j * n) {
          geometric += 2;
        }
        if (2 * j * n % (j + n) == 0) {
          harmonic += 2;
        }
      }
      assertEquals(Z.valueOf(harmonic), h.next());
      assertEquals(Z.valueOf(harmonic), h2.next());
      assertEquals(Z.valueOf(geometric), g.next());
    }
  }
}
