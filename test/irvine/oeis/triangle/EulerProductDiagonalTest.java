package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.a000.A000009;
import irvine.oeis.a000.A000041;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class EulerProductDiagonalTest extends TestCase {

  public void testPartitions() {
    final EulerProductDiagonal ordinary = new EulerProductDiagonal((n, j, r) -> Z.ONE);
    final EulerProductDiagonal distinct = new EulerProductDiagonal((n, j, r) -> (r & 1) == 0 ? Z.NEG_ONE : Z.ONE);
    final A000041 partitions = new A000041();
    final A000009 strict = new A000009();
    for (int n = 0; n < 20; ++n) {
      assertEquals(partitions.next(), ordinary.next());
      assertEquals(strict.next(), distinct.next());
    }
  }
}
