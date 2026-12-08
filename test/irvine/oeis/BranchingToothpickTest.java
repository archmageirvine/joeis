package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a182.A182838;
import irvine.oeis.a182.A182840;
import irvine.oeis.a194.A194270;
import irvine.oeis.a194.A194276;
import irvine.oeis.a194.A194278;
import irvine.oeis.a194.A194283;
import irvine.oeis.a194.A194700;
import irvine.oeis.a220.A220500;
import junit.framework.TestCase;

/**
 * Tests for blocked centers and exact polygon boundaries.
 * @author Gregory Morse
 */
public class BranchingToothpickTest extends TestCase {

  private static void prefix(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testTerminalHalves() {
    final Sequence full = new A194270();
    final Sequence halves = new A194700();
    for (int k = 0; k < 15; ++k) {
      assertEquals(full.next(), halves.next());
    }
    assertEquals(Z.valueOf(517), full.next());
    assertEquals(Z.valueOf(533), halves.next());
    prefix(new A220500().skip(5), 51, 75, 99, 135, 175, 207, 251, 315, 409);
  }

  public void testHoneycombSeeds() {
    prefix(new A182840(), 0, 1, 5, 13, 27, 43, 57, 81, 119, 151);
    prefix(new A182838(), 0, 1, 3, 7, 11, 15, 21, 31, 39, 43);
  }

  public void testFacesAndDiscoveries() {
    prefix(new A194276(), 0, 0, 0, 0, 1, 3, 4, 5, 6, 7, 9);
    prefix(new A194278(), 0, 0, 0, 0, 2, 8, 14, 16, 26, 38, 46);
    prefix(new A194283(), 4, 5, 6, 7, 8, 9, 10, 11, 13, 14, 16, 21);
  }
}
