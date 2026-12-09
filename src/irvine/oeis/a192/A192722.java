package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A192722 T(n,k) = Sum of multinomial(n; n_1,n_2,...,n_k)^2, where the sum extends over all compositions (n_1,n_2,...,n_k) of n into exactly k nonnegative parts.
 * (n_1,n_2,...,n_k) of n into exactly k nonnegative parts.
 * @author Gregory Morse
 */
public class A192722 extends Triangle {

  /** Construct the sequence. */
  public A192722() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    // Both rows and columns are indexed internally from zero; actual block sizes are positive.
    final long size = n + 1L;
    Z total = Z.ZERO;
    Z binomial = Z.valueOf(size);
    for (int j = 1; j <= n - k + 1; ++j) {
      total = total.add(binomial.square().multiply(get(n - j, k - 1)));
      binomial = binomial.multiply(size - j).divide(j + 1);
    }
    return total;
  }
}
