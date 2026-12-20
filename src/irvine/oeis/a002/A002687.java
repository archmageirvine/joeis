package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A002687 Numerators of coefficients for repeated integration.
 * @author Sean A. Irvine
 */
public class A002687 extends Sequence1 {

  private int mN = 0;

  protected Q a(final int n) {
    // Integrate the falling factorial twice term by term.
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(new Q(Functions.STIRLING1.z(n, k), (k + 1L) * (k + 2)));
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }

  @Override
  public Z next() {
    return a(++mN).num();
  }
}
