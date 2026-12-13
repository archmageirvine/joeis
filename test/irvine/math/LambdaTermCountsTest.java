package irvine.math;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a220.A220894;
import irvine.oeis.a259.A259356;
import irvine.oeis.a262.A262301;
import junit.framework.TestCase;

/**
 * Tests the lambda term counts and the distribution by abstraction count.
 * @author Gregory Morse
 */
public class LambdaTermCountsTest extends TestCase {

  public void testAbstractionDistribution() {
    final Sequence totals = new A220894();
    final Sequence triangle = new A259356();
    for (int n = 0; n <= 13; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(triangle.next());
      }
      assertEquals(totals.next(), sum);
    }
  }

  public void testVariableSizes() {
    final int binders = 5;
    assertEquals(Z.FIVE, new LambdaTermCounts(LambdaTermCounts.VariableSize.ZERO).get(0, binders));
    assertEquals(Z.FIVE, new LambdaTermCounts(LambdaTermCounts.VariableSize.UNIT).get(1, binders));
    assertEquals(Z.ONE, new LambdaTermCounts(LambdaTermCounts.VariableSize.INDEX).get(1, binders));
  }

  public void testLinearNormal() {
    final Sequence seq = new A262301();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.THREE, seq.next());
    assertEquals(Z.valueOf(26), seq.next());
  }
}
