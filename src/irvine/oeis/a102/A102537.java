package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A102537 Triangle T(n,k) read by rows: (1/n) * C(2n+k,k-1) * C(n,k); n, k &gt;= 1.
 * @author Gregory Morse
 */
public class A102537 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A102537() {
    super(1, 1, 1, (n, k) -> new Q(1, n).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).add(k), Z.valueOf(k).subtract(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).toZ());
  }
}
