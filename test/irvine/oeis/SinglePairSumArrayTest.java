package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;
import junit.framework.TestCase;

/**
 * Test orientation and antidiagonal order of single pair sums.
 * @author Gregory Morse
 */
public class SinglePairSumArrayTest extends TestCase {

  public void testOrder() {
    final SinglePairSumArray array = new SinglePairSumArray(2, 2, Directions.HORIZONTAL_ANTIDIAGONAL, false);
    for (final int value : new int[] {2, 4, 4, 7, 13, 8}) {
      assertEquals(Z.valueOf(value), array.next());
    }
    final Sequence squares = new ArraySelector(1, array, 1, n -> new int[] {n, n});
    assertEquals(Z.TWO, squares.next());
    assertEquals(Z.valueOf(13), squares.next());
    assertEquals(Z.valueOf(8), array.matrixElement(3, 1));
    assertEquals(Z.valueOf(7), array.matrixElement(1, 3));
  }
}
