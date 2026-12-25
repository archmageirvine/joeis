package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A109767 Triangle T(n,k), 0 &lt;= k &lt;= n, defined by T(n,k) = 2^k*A001497(n,k).
 * @author Gregory Morse
 */
public class A109767 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A109767() {
    super(0, 0, 0, (n, k) -> new Q(Functions.FACTORIAL.z(Z.TWO.multiply(n).subtract(k)).multiply(Z.ONE.shiftLeft(k)), Functions.FACTORIAL.z(k).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)))).toZ());
  }
}
