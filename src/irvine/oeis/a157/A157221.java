package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A157221 Triangle T(n, k) = Eulerian(n*f(n, k) + 1, f(n, k)), where f(n, k) = k if k &lt;= floor(n/2) otherwise n-k, read by rows.
 * @author Gregory Morse
 */
public class A157221 extends LambdaTriangle {

  /** Construct the sequence. */
  public A157221() {
    super(0, (n, k) -> {
      final long f = Math.min(k, n - k);
      return Functions.EULERIAN1.z(n * f + 1, f);
    });
  }
}
