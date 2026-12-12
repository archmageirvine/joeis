package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Cross-check block counts for small words and multiplicities.
 * @author Gregory Morse
 */
public class CompositionMultisetCountsTest extends TestCase {

  public void testShuffles() {
    assertEquals(Z.ONE, CompositionMultisetCounts.count(new int[0], false));
    assertEquals(Z.THREE, CompositionMultisetCounts.count(new int[] {1, 1, 1}, false));
    assertEquals(Z.FIVE, CompositionMultisetCounts.count(new int[] {1, 2, 3}, false));
  }

  public void testMultisetBlockTypes() {
    assertEquals(Z.ONE, CompositionMultisetCounts.count(new int[0], true));
    assertEquals(Z.THREE, CompositionMultisetCounts.count(new int[] {3}, true));
    assertEquals(Z.EIGHT, CompositionMultisetCounts.count(new int[] {2, 2}, true));
  }
}
