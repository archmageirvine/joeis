package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002689 Denominators of coefficients for repeated integration.
 * @author Sean A. Irvine
 */
public class A002689 extends Sequence0 {

  private int mN = 0;

  protected Q a(final int n) {
    // Integrate the falling factorial term by term.
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(new Q(Functions.STIRLING1.z(n, k), k + 1L));
    }
    return sum.divide(Functions.FACTORIAL.z(n - 1));
  }

  @Override
  public Z next() {
    return a(++mN).den();
  }
}
