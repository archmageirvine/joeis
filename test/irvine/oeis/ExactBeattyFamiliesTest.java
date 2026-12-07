package irvine.oeis;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.BeattySumsComplement;
import irvine.oeis.cons.IrrationalBeattySequence;
import junit.framework.TestCase;

/**
 * Tests for certified Beatty floors and sums-complements.
 * @author Gregory Morse
 */
public class ExactBeattyFamiliesTest extends TestCase {

  public void testAlmostIntegral() {
    final CR epsilon = CR.SQRT2.divide(CR.valueOf(Z.ONE.shiftLeft(180)));
    final DirectSequence above = new IrrationalBeattySequence(0, CR.ONE.add(epsilon));
    final DirectSequence below = new IrrationalBeattySequence(0, CR.ONE.subtract(epsilon));
    assertEquals(Z.ONE, above.a(1));
    assertEquals(Z.TWO.negate(), above.a(-1));
    assertEquals(Z.ZERO, below.a(1));
    assertEquals(Z.NEG_ONE, below.a(-1));
    assertEquals(Z.ZERO, below.a(0));
  }

  public void testSumsComplement() {
    final Sequence seq = new BeattySumsComplement(CR.FIVE.sqrt());
    final int[] beatty = new int[320];
    for (int k = 0; k < beatty.length; ++k) {
      beatty[k] = Z.valueOf(5L * k * k).sqrt().intValueExact();
    }
    final boolean[] attainable = new boolean[150];
    for (int j = 0; j < beatty.length; ++j) {
      for (int k = j + 1; k < beatty.length; ++k) {
        final int diff = beatty[k] - beatty[j];
        if (diff >= attainable.length) {
          break;
        }
        attainable[diff] = true;
      }
    }
    for (int n = 1; n < attainable.length; ++n) {
      if (!attainable[n]) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}
