package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a066.A066099;
import junit.framework.TestCase;

/**
 * Test the generated ranks against direct filtering of the composition table.
 * @author Gregory Morse
 */
public class MonotoneCompositionRanksTest extends TestCase {

  public void testMonotoneRanks() {
    final Sequence parts = new A066099();
    final Sequence increasing = new MonotoneCompositionRanks(true);
    final Sequence decreasing = new MonotoneCompositionRanks(false);
    assertEquals(Z.ZERO, increasing.next());
    assertEquals(Z.ZERO, decreasing.next());
    for (int k = 1; k < 4096; ++k) {
      int remaining = Integer.SIZE - Integer.numberOfLeadingZeros(k);
      int previous = parts.next().intValueExact();
      remaining -= previous;
      boolean inc = true;
      boolean dec = true;
      while (remaining > 0) {
        final int value = parts.next().intValueExact();
        inc &= previous < value;
        dec &= previous > value;
        remaining -= value;
        previous = value;
      }
      if (inc) {
        assertEquals(Z.valueOf(k), increasing.next());
      }
      if (dec) {
        assertEquals(Z.valueOf(k), decreasing.next());
      }
    }
  }
}
