package irvine.oeis.a163;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A163269 T(n,k) = largest coefficient in the expansion of (1 + ... + x^(n-1))^(2*k).
 * @author Gregory Morse
 */
public class A163269 extends LambdaTriangle {

  /** Construct the sequence. */
  public A163269() {
    super(1, 1, 1, (r, n) -> central(n, r - n + 1));
  }

  /**
   * Central coefficient of the 2k-th power of the sum of the first n monomials.
   * @param n number of monomials
   * @param k half the power
   * @return the central coefficient
   */
  public static Z central(final long n, final long k) {
    if (k == 0) {
      return Z.ONE;
    }
    final long d = (n - 1) * k;
    Z sum = Z.ZERO;
    for (long j = 0; j <= d / n; ++j) {
      final Z term = Binomial.binomial(2 * k, j).multiply(Binomial.binomial(d - j * n + 2 * k - 1, 2 * k - 1));
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
