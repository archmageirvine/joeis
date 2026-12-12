package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.group.ReducedTotientInverse;
import irvine.math.z.Z;
import irvine.oeis.a002.A002174;
import irvine.oeis.a002.A002396;
import junit.framework.TestCase;

/**
 * Check minimum reduced-totient preimages by direct enumeration.
 * @author Gregory Morse
 */
public class ReducedTotientMinimaTest extends TestCase {

  public void testSmallest() {
    final int[] min = new int[61];
    for (int m = 1; m <= 8192; ++m) {
      final int n = Functions.CARMICHAEL_LAMBDA.i(m);
      if (n < min.length && min[n] == 0) {
        min[n] = m;
      }
    }
    for (int n = 1; n < min.length; ++n) {
      assertEquals("exponent " + n, Z.valueOf(min[n]), ReducedTotientInverse.smallest(Z.valueOf(n)));
    }
  }

  public void testSequenceInterfaces() {
    final Sequence range = new A002174();
    final Sequence inverse = new A002396();
    assertFalse(range instanceof DirectSequence);
    assertFalse(inverse instanceof DirectSequence);
    assertEquals(Arrays.asList(Z.ONE, Z.TWO, Z.FOUR, Z.SIX),
      Arrays.asList(range.next(), range.next(), range.next(), range.next()));
    assertEquals(Arrays.asList(Z.ONE, Z.THREE, Z.FIVE, Z.SEVEN),
      Arrays.asList(inverse.next(), inverse.next(), inverse.next(), inverse.next()));
  }
}
