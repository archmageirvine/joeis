package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the continued use of short rows against independent calls.
 * @author Gregory Morse
 */
public class CircularZeroProductTableTest extends TestCase {

  public void testCachedShortRows() {
    final CircularZeroProductTable table = new CircularZeroProductTable();
    final CircularZeroProductWords direct = new CircularZeroProductWords();
    for (final int n : new int[] {3, 5, 6, 7}) {
      for (final int k : new int[] {8, 10, 9}) {
        assertEquals(direct.matrixElement(n, k), table.matrixElement(n, k));
      }
    }
    assertEquals(Z.ONE, table.next());
    assertEquals(Z.ONE, table.next());
    assertEquals(Z.NINE, table.next());
  }
}
