package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A337940 Triangle read by rows: T(n, k) = T(n+2) - T(n-k), with the triangular numbers T = A000217, for n &gt;= 1, k = 1, 2, ..., n.
 * @author Gregory Morse
 */
public class A337940 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A337940() {
    super(1, 1, 1, (n, k) -> Functions.TRIANGULAR.z(n + 2).subtract(Functions.TRIANGULAR.z(n - k)));
  }
}
