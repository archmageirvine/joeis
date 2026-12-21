package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173881 Triangle T(n,k) = k*binomial(n,k)*binomial(n-1,k) with T(n,0) = T(n,n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A173881 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173881() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))));
  }
}
