package irvine.oeis.array;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests strip boundaries and the two color rules.
 * @author Gregory Morse
 */
public class NeighborColoringsTest extends TestCase {

  public void testComplement() {
    final NeighborColorings s = new NeighborColorings(2, 3, true, true, false, false);
    assertEquals(Z.THREE, s.next());
    assertEquals(Z.valueOf(15), s.next());
    assertEquals(Z.valueOf(81), s.next());
  }

  public void testCycle() {
    final NeighborColorings s = new NeighborColorings(2, 4, true, true, false, true);
    assertEquals(Z.ZERO, s.next());
    assertEquals(Z.TWO, s.next());
  }

  public void testSlanted() {
    final NeighborColorings s = new NeighborColorings(2, 3, false, true, true, false);
    assertEquals(Z.ZERO, s.next());
    assertEquals(Z.valueOf(9), s.next());
  }
}
