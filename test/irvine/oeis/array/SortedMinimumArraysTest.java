package irvine.oeis.array;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class SortedMinimumArraysTest extends TestCase {

  public void testSquare() {
    final SortedMinimumArrays seq = new SortedMinimumArrays(2, 3, true, true, true, true, false, false);
    assertEquals(Z.THREE, seq.next());
    assertEquals(Z.THREE, seq.next());
  }
}
