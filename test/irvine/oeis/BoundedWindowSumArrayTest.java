package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests of bounded block sums.
 * @author Gregory Morse
 */
public class BoundedWindowSumArrayTest extends TestCase {

  public void testPairs() {
    final BoundedWindowSumArray array = new BoundedWindowSumArray(2, 1);
    // Binary words without consecutive ones.
    assertEquals(Z.valueOf(13), array.matrixElement(4, 1));
    assertEquals(Z.THREE, array.matrixElement(1, 1));
    assertEquals(Z.valueOf(6), array.matrixElement(1, 2));
  }

  public void testTriples() {
    final Sequence seq = new BoundedWindowSumArray(3, 1);
    for (final int value : new int[] {4, 10, 6, 20, 20, 9}) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }
}
