package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156995 Triangle T(n, k) = 2*n*binomial(2*n-k, k)*(n-k)!/(2*n-k), with T(0, 0) = 2, read by rows.
 * @author Gregory Morse
 */
public class A156995 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156995() {
    super(0, 0, 0, (n, k) -> (Z.valueOf(n).equals(Z.ZERO) ? new Q(Z.TWO) : new Q(Z.TWO.multiply(n).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k), Z.valueOf(k))).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k))), Z.TWO.multiply(n).subtract(k))).toZ());
  }
}
