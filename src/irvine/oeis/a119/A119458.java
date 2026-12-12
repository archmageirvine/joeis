package irvine.oeis.a119;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A119458 Triangle read by rows: T(n,k) is the number of (marked) circular binary words of length n having k occurrences of 00 (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A119458 extends LambdaTriangle {

  /** Construct the sequence. */
  public A119458() {
    super(0, A119458::count);
  }

  private static Z count(final int n, final int k) {
    if (k == n) {
      return Z.ONE;
    }
    Z result = k == 0 ? Z.ONE : Z.ZERO;
    for (int zeros = k + 1; zeros < n; ++zeros) {
      final int runs = zeros - k;
      if (runs <= n - zeros) {
        result = result.add(Binomial.binomial(zeros - 1, runs - 1)
          .multiply(Binomial.binomial(n - zeros - 1, runs - 1)).multiply(n).divide(runs));
      }
    }
    return result;
  }
}
