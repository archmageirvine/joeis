package irvine.oeis.a077;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A077599 Sequence of n such that -1 is a "double" root for M(n,x) (i.e., M(n,x)=(x+1)^2*Q(n,x)).
 * @author Sean A. Irvine
 */
public class A077599 extends Sequence1 {

  private final List<Z> mValues = new ArrayList<>();

  @Override
  public Z next() {
    while (true) {
      final int n = mValues.size() + 1;
      // Apply x*d/dx to M(n,x) = 1 + x*Sum_{k<n} floor(n/k)*M(k,x).
      // Store M(k,-1) - M'(k,-1); M(k,-1) is the Moebius function.
      Z derivative = Z.ZERO;
      for (int k = 1; k < n; ++k) {
        derivative = derivative.add(mValues.get(k - 1).multiply(n / k));
      }
      final int mu = Functions.MOBIUS.i(n);
      mValues.add(Z.valueOf(mu).subtract(derivative));
      if (mu == 0 && derivative.isZero()) {
        return Z.valueOf(n);
      }
    }
  }
}
