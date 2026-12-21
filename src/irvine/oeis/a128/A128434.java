package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A128434 Triangle, read by rows, T(n,k) = denominator of the maximum of the k-th Bernstein polynomial of degree n; numerator is A128433.
 * @author Gregory Morse
 */
public class A128434 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A128434() {
    super(0, 0, 0, (n, k) ->
      ((Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.ONE) : new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(k))).multiply(new Q(Z.valueOf(n).subtract(k)).pow(Z.valueOf(n).subtract(k).longValueExact())).divide(Z.valueOf(n).pow(n))).den());
  }
}
