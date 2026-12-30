package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A238158 Bicycle lock numbers: triangle T(n,k) with 1&lt;=k&lt;=n, where T(n,k) is the maximum value of min{xy, (n-x)(k-y)} over 0 &lt;= x &lt;= n, 0 &lt;= y &lt;= k for integers x, y.
 * @author Gregory Morse
 */
public class A238158 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A238158() {
    super(1, 1, 1, (n, k) -> {
      long best = 0;
      for (long y = 0; y <= k; ++y) {
        // The two products cross at x = n*(k-y)/k.
        final long x = n * (k - y) / k;
        best = Math.max(best, Math.max(x * y, (n - x - 1) * (k - y)));
      }
      return Z.valueOf(best);
    });
  }
}
