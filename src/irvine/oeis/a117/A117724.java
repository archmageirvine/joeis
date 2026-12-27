package irvine.oeis.a117;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A117724 Triangle T(n,k) = coefficient [x^n] of x^2/(1-(k+1)*x^2-x^3) for row n, and columns k = 0..n, read by rows.
 * @author Gregory Morse
 */
public class A117724 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    final int d = n - 2;
    Z sum = Z.ZERO;
    for (int j = d & 1; j <= d / 3 && d >= 0; j += 2) {
      final int i = (d - 3 * j) / 2;
      sum = sum.add(Binomial.binomial(i + j, j).multiply(Z.valueOf(k + 1L).pow(i)));
    }
    return sum;
  }
}
