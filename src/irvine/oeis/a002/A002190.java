package irvine.oeis.a002;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002190 Sum_{n&gt;=0} a(n)*x^n/n!^2 = -log(BesselJ(0,2*sqrt(x))).
 * @author Sean A. Irvine
 */
public class A002190 extends Sequence0 {

  private final ArrayList<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    // Differentiate the generating function and multiply by J_0(2*sqrt(x)).
    final int n = mA.size();
    Z sum = Z.valueOf((n & 1) == 0 ? -n : n);
    for (int k = 1; k < n; ++k) {
      final Z t = Binomial.binomial(n, k).square().multiply(k).multiply(mA.get(k));
      sum = sum.signedAdd(((n - k) & 1) == 1, t);
    }
    final Z res = n == 0 ? Z.ZERO : sum.divide(n);
    mA.add(res);
    return res;
  }
}
