package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A320085 Triangle read by rows, 0 &lt;= k &lt;= n: T(n,k) is the numerator of the derivative of the k-th Bernstein basis polynomial of degree n evaluated at the interval midpoint t = 1/2; denominator is A320086.
 * @author Gregory Morse
 */
public class A320085 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A320085() {
    super(0, 0, 0, (n, k) ->
      new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))
        .subtract(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))).multiply(n))
        .divide(new Q(Z.TWO).pow(Z.valueOf(n).subtract(1).longValueExact())).num());
  }
}
