package irvine.oeis.a380;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380680 G.f. A(x) = Sum_{n=-oo..+oo} x^(n^2) * (2 - x^n)^n/(1 - 2*x^n)^n.
 * @author Gregory Morse
 */
public class A380680 extends LambdaSequence {
  /** Construct the sequence. */
  public A380680() {
    super(0, A380680::coefficient);
  }

  private static Z coefficient(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int m = 1; (long) m * m <= n; ++m) {
      final long remainder = n - (long) m * m;
      if (remainder % m == 0) {
        final long k = remainder / m;
        for (int j = 0; j <= m && j <= k; ++j) {
          final Z term = Binomial.binomial(m, j).multiply(Binomial.binomial(m + k - j - 1, k - j))
            .shiftLeft(Math.toIntExact(m + k - 2L * j));
          sum = sum.signedAdd((j & 1) == 0, term);
        }
      }
    }
    return sum.multiply2();
  }
}
