package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054379 Reduced numerators of the coefficients in a series expansion for Gamma[x].
 * @author Sean A. Irvine
 */
public class A054379 extends Sequence1 {

  private int mN = 0;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    final int n = ++mN;
    // Integrate the rising factorial times 2x - 1 term by term.
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(new Q(Functions.STIRLING1.z(n, k).abs().multiply(k), (k + 1L) * (k + 2)));
    }
    return select(sum);
  }
}
