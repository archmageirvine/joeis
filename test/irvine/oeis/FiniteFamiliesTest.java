package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests finite enumerations.
 * @author Gregory Morse
 */
public class FiniteFamiliesTest extends TestCase {

  private void check(final Sequence seq, final long... values) {
    for (final long v : values) {
      assertEquals(Z.valueOf(v), seq.next());
    }
    assertNull(seq.next());
  }

  public void testProducts() {
    check(new HookProducts(4), 8, 8, 12, 24, 24);
    check(new DigitProductTrajectory(39), 39, 27, 14, 4);
    check(new DigitProductTrajectory(103), 103, 0);
  }

  public void testSquares() {
    check(new DistinctSquareSuffixes(2, false), 2, 1);
    check(new DistinctSquareSuffixes(3, true), 1, 1);
  }
}
