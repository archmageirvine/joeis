package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a066.A066099;
import junit.framework.TestCase;

/**
 * Test the binary-rank alternating sums against the composition table.
 * @author Gregory Morse
 */
public class AlternatingCompositionSequenceTest extends TestCase {

  public void testAgainstCompositionTable() {
    final Sequence parts = new A066099();
    assertEquals(0, AlternatingCompositionSequence.alternatingSum(Z.ZERO, false));
    assertEquals(0, AlternatingCompositionSequence.alternatingSum(Z.ZERO, true));
    for (int k = 1; k < 4096; ++k) {
      int remaining = Integer.SIZE - Integer.numberOfLeadingZeros(k);
      int sum = 0;
      int sign = 1;
      while (remaining > 0) {
        final int part = parts.next().intValueExact();
        assertTrue(part > 0 && part <= remaining);
        remaining -= part;
        sum += sign * part;
        sign = -sign;
      }
      assertEquals(sum, AlternatingCompositionSequence.alternatingSum(Z.valueOf(k), false));
      assertEquals(sign == 1 ? -sum : sum, AlternatingCompositionSequence.alternatingSum(Z.valueOf(k), true));
    }
  }
}
