package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class GridOccupanciesTest extends TestCase {

  public void testOrthogonal() {
    final Sequence seq = new GridOccupancies(2, GridOccupancies.HORIZONTAL | GridOccupancies.VERTICAL, 9, false);
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.valueOf(9), seq.next());
    assertEquals(Z.valueOf(64), seq.next());
  }

  public void testSquare() {
    final Sequence seq = new GridOccupancies(2, GridOccupancies.KING | GridOccupancies.STAY, 9, false);
    assertEquals(Z.THREE, seq.next());
    // Each of four pieces can reach every square, giving C(7,3) occupancies.
    assertEquals(Z.valueOf(35), seq.next());
  }
}
