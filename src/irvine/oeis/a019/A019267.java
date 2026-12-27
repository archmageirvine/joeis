package irvine.oeis.a019;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A019267 From an asymptotic expansion for Pi.
 * @author Gregory Morse
 */
public class A019267 extends Sequence0 {

  private final List<Q> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      return Z.ONE;
    }
    // With t = -1/n, consecutive central binomial coefficients give
    // (1-t)A(t/(1-t)) = (1-t/2)^2 A(t). Compare coefficients of t^(n+1).
    Q s = mA.get(n - 1).divide(4);
    for (int k = 2; k < n; ++k) {
      s = s.subtract(mA.get(k).multiply(Binomial.binomial(n - 1, k - 2)));
    }
    mA.add(s.divide(n));
    return mA.get(n).num();
  }
}
