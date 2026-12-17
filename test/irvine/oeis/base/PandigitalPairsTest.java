package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PandigitalPairsTest extends TestCase {

  public void testPairs() {
    assertEquals(12, new PandigitalPairs(5, false).size());
    assertEquals(0, new PandigitalPairs(6, false).size());
    assertEquals(Z.ONE, new PandigitalPairs(987654320, false).next());
    assertEquals(0, new PandigitalPairs(987654321, false).size());
    assertEquals(4, new PandigitalPairs(4, true).size());
  }
}
