package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135894 Triangle R, read by rows, where column k of R equals column 0 of P^(2k+1) where P=A135880.
 * @author Gregory Morse
 */
public class A135894 extends Triangle {

  private final A135880 mP = new A135880();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return mP.get(n, 0);
    }
    // R=P diag(1,P).
    Z z = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      z = z.add(mP.get(n, j).multiply(mP.get(j - 1, k - 1)));
    }
    return z;
  }
}
