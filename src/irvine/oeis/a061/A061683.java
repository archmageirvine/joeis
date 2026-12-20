package irvine.oeis.a061;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A061683 Generalized Bell numbers.
 * @author Sean A. Irvine
 */
public class A061683 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Differentiate the exponential and scale by (n+1)*(n!)^3.
    Q sum = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(new Q(Binomial.binomial(n, k).pow(3).multiply(k).multiply(mA.get(n - k)), (k + 1L) * (n - k + 1)));
    }
    final Z t = sum.multiply(n + 1).divide(n).toZ();
    mA.add(t);
    return t;
  }
}
