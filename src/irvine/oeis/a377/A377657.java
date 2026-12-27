package irvine.oeis.a377;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A377657 Array read by ascending antidiagonals: A(n, k) = Sum_{j=0..k} tan(j*Pi/(1 + 2*k))^(2*n).
 * @author Gregory Morse
 */
public class A377657 extends LambdaTriangle {

  // The imaginary part of (1 + i x)^(2k+1), divided by x, gives the
  // polynomial in x^2 for the nonzero squared tangents. Use Newton's sums.
  private static Z powerSum(final int n, final int k) {
    final Z[] s = new Z[n + 1];
    s[0] = Z.valueOf(k + 1);
    for (int j = 1; j <= n; ++j) {
      Z sum = Z.ZERO;
      for (int i = 1; i <= Math.min(j, k); ++i) {
        final Z t = Binomial.binomial(2L * k + 1, 2L * i).multiply(i == j ? Z.valueOf(i) : s[j - i]);
        sum = (i & 1) == 1 ? sum.add(t) : sum.subtract(t);
      }
      s[j] = sum;
    }
    return s[n];
  }

  /** Construct the sequence. */
  public A377657() {
    super(0, (n, k) -> powerSum(n - k, k));
  }
}
