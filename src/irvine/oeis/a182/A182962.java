package irvine.oeis.a182;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A182962 E.g.f. satisfies: A(x) = exp( x/(1 - x*A'(x)/A(x)) ).
 * @author Sean A. Irvine
 */
public class A182962 extends Sequence0 {

  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mLog.add(Z.ZERO);
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // With L = log(A), L = x + x*L*L' and A' = A*L'.
    Z log = n == 1 ? Z.ONE : Z.ZERO;
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      final Z t = Binomial.binomial(n - 1, k - 1).multiply(mLog.get(k));
      log = log.add(t.multiply(mLog.get(n - k)).multiply(n));
      sum = sum.add(t.multiply(mA.get(n - k)));
    }
    mLog.add(log);
    mA.add(sum.add(log));
    return mA.get(n);
  }
}
