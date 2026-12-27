package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A064984 Triangle of coefficients T[n,m] of polynomials n, n^2, (n+2n^3)/3, n^2(2+n^2)/3, n(3+10n^2+2n^4)/15, etc. after multiplication by the denominators (A049606).
 * @author Gregory Morse
 */
public class A064984 extends Triangle {

  /** Construct the sequence. */
  public A064984() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Before scaling, P_m(x) = [t^m] ((1+t)/(1-t))^x / 2, m = n+1.
    // Differentiate, then multiply P_m by the odd part of m!.
    final long odd = n >> Integer.numberOfTrailingZeros(n);
    return get(n - 1, k - 1).multiply2().add(get(n - 2, k).multiply(odd * (n - 1))).shiftRight(Integer.numberOfTrailingZeros(n + 1));
  }
}
