package irvine.oeis.a336;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A336665 a(n) = (n!)^2 * [x^n] 1 / BesselJ(0,2*sqrt(x))^n.
 * @author Gregory Morse
 */
public class A336665 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // If f is the Bessel series and g = f^(-n), then f*g' = -n*f'*g.
    final int n = ++mN;
    final Z[] a = new Z[n + 1];
    a[0] = Z.ONE;
    for (int m = 1; m <= n; ++m) {
      Z sum = Z.ZERO;
      for (int k = 1; k <= m; ++k) {
        final Z term = Binomial.binomial(m, k).square().multiply(a[m - k]).multiply(m + (n - 1L) * k);
        sum = sum.signedAdd((k & 1) != 0, term);
      }
      a[m] = sum.divide(m);
    }
    return a[n];
  }
}
