package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test the common-degree optimization against ordinary multiplication.
 * @author Gregory Morse
 */
public class DivisorProductSumTest extends TestCase {

  public void testDegree() {
    for (final boolean reciprocal : new boolean[] {false, true}) {
      final Sequence a = new DivisorProductSum(DivisorProductSum.Form.LOGARITHMIC, reciprocal, (k, d) -> d, DivisorProductSum.COMMON_DEGREE, (k, d) -> 1);
      final Sequence b = new DivisorProductSum(DivisorProductSum.Form.LOGARITHMIC, reciprocal, (k, d) -> d, (k, d) -> k, (k, d) -> 1);
      for (int k = 1; k < 40; ++k) {
        assertEquals(a.next(), b.next());
      }
    }
  }

  public void testImplicit() {
    final Sequence s = new DivisorProductSum(DivisorProductSum.Form.IMPLICIT, false, (k, d) -> d, DivisorProductSum.COMMON_DEGREE, (k, d) -> 1);
    assertEquals(Z.ONE, s.next());
    assertEquals(Z.ONE, s.next());
    assertEquals(Z.TWO, s.next());
    assertEquals(Z.FOUR, s.next());
  }
}
