package irvine.oeis.a375;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A375453 Expansion of g.f. A(x) satisfying A(x)^2 = A( x^2/(1-2*x)^3 ).
 * @author Gregory Morse
 */
public class A375453 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size() + 1;
    if (n == 1) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // Compare coefficients of degree n+1 on both sides.
    Z sum = Z.ZERO;
    for (int k = 1; 2 * k <= n + 1; ++k) {
      sum = sum.add(mA.get(k - 1).multiply(Binomial.binomial(n + k, n + 1 - 2 * k)).shiftLeft(n + 1 - 2 * k));
    }
    for (int k = 2; k < n; ++k) {
      sum = sum.subtract(mA.get(k - 1).multiply(mA.get(n - k)));
    }
    final Z result = sum.divide2();
    mA.add(result);
    return result;
  }
}
