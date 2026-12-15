package irvine.oeis;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.PrimeRatioApproximations.Side;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimeRatioApproximationsTest extends TestCase {

  public void testTies() {
    final Sequence s = new PrimeRatioApproximations(new Q(3), Side.BOTH, true);
    for (final int n : new int[] {7, 5, 17, 13, 23, 19}) {
      assertEquals(Z.valueOf(n), s.next());
    }
  }

  public void testExact() {
    final Sequence s = new PrimeRatioApproximations(Q.ONE, Side.BOTH, true);
    assertEquals(Z.THREE, s.next());
    assertEquals(Z.TWO, s.next());
  }

  public void testLower() {
    final Sequence s = new PrimeRatioApproximations(CR.TWO.sqrt(), Side.LOWER, false);
    assertEquals(Z.TWO, s.next());
    assertEquals(Z.FIVE, s.next());
    assertEquals(Z.valueOf(29), s.next());
  }
}
