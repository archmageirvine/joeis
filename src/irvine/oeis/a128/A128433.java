package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A128433 Triangle, read by rows, T(n,k) = numerator of the maximum of the k-th Bernstein polynomial of degree n; denominator is A128434.
 * @author Gregory Morse
 */
public class A128433 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A128433() {
    super(0, 0, 0, (n, k) ->
      ((Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.ONE) : new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(k))).multiply(new Q(Z.valueOf(n).subtract(k)).pow(Z.valueOf(n).subtract(k).longValueExact())).divide(Z.valueOf(n).pow(n))).num());
  }
}
