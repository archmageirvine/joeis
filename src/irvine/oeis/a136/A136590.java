package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A136590 Triangle of trinomial logarithmic coefficients: A027907(n,k) = Sum_{i=0..k} T(k,i)*n^i/k!.
 * @author Gregory Morse
 */
public class A136590 extends Triangle {

  /** Construct the sequence. */
  public A136590() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // log(1+x+x^2) = log(1-x^3) - log(1-x).
    Z sum = Z.ZERO;
    Z f = Z.ONE;
    for (int i = 1; i <= n - k + 1; ++i) {
      sum = sum.add(get(n - i, k - 1).multiply(f).multiply(i % 3 == 0 ? -2 : 1));
      f = f.multiply(n - i);
    }
    return sum;
  }
}
