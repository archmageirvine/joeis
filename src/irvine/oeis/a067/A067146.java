package irvine.oeis.a067;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * A067146 Shifts left under exponential reversion.
 * @author Sean A. Irvine
 */
public class A067146 extends A067145 {

  @Override
  protected Q coefficient(final int n, final Q prev) {
    return prev.divide(n);
  }

  @Override
  protected Z scale(final int n, final Q term) {
    return term.multiply(Functions.FACTORIAL.z(n)).toZ();
  }
}
