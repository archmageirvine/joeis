package irvine.oeis.a123;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A123114 a(n) = Sum_{r&gt;0,s&gt;0} binomial(r*s-1,n-1)/2^(r+s).
 * @author Gregory Morse
 */
public class A123114 extends Sequence1 {

  private final List<Z> mMoments = new ArrayList<>();
  private Z[] mStirling = {Z.ONE};

  @Override
  public Z next() {
    final int n = mStirling.length;
    // Coefficients of B' = exp(x) / (2 - exp(x)).
    Z moment = Z.ONE;
    for (int j = 0; j < n - 1; ++j) {
      moment = moment.add(Binomial.binomial(n - 1, j).multiply(mMoments.get(j)));
    }
    mMoments.add(moment);
    final Z[] next = new Z[n + 1];
    next[0] = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      next[k] = mStirling[k - 1].subtract(k < n ? mStirling[k].multiply(n - 1) : Z.ZERO);
    }
    mStirling = next;
    Z result = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      result = result.add(next[k].multiply(mMoments.get(k - 1).square()));
    }
    return result.divide(Functions.FACTORIAL.z(n - 1));
  }
}
