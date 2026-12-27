package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A366858 Array read by ascending antidiagonals: A(n, k) = n! * [x^n] exp((k-1)*x)*(k*cosh(sqrt(k)*x) + sqrt(k)*sinh(sqrt(k)*x))/k, with 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A366858 extends LambdaTriangle {

  private static Z entry(final int n, final long k) {
    Z a = Z.ONE;
    Z b = Z.valueOf(k);
    for (int j = 2; j <= n; ++j) {
      final Z t = b.multiply(2 * (k - 1)).add(a.multiply(k - (k - 1) * (k - 1)));
      a = b;
      b = t;
    }
    return b;
  }

  /** Construct the sequence. */
  public A366858() {
    super(1, (n, k) -> entry(n - k + 1, k + 1));
  }
}
