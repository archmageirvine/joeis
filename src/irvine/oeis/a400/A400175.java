package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A400175 Array read by ascending antidiagonals: A(n,k) = n! * [x^n] ((1 + k*x)/(1 - k*x))^(1/k), with 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A400175 extends LambdaTriangle {

  private static Z entry(final int n, final long k) {
    Z a = Z.ONE;
    Z b = Z.TWO;
    for (long j = 2; j <= n; ++j) {
      final Z t = b.multiply2().add(a.multiply(k * k).multiply((j - 1) * (j - 2)));
      a = b;
      b = t;
    }
    return n == 0 ? a : b;
  }

  /** Construct the sequence. */
  public A400175() {
    super(0, (n, k) -> entry(n - k, k + 1));
  }
}
