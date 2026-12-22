package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173075 T(n,k) = binomial(n, k) - 1 + q^(floor(n/2))*binomial(n-2, k-1) for 0 &lt; k &lt; n with T(n,0) = T(n,n) = 1 and q = 1. Triangle read by rows.
 * @author Gregory Morse
 */
public class A173075 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173075() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).subtract(1).add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k).subtract(1))));
  }
}
