package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A122076 Coefficients of a generalized Jaco-Lucas polynomial (even indices) read by rows.
 * @author Gregory Morse
 */
public class A122076 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A122076() {
    super(0, 0, 0, (n, k) -> n == 0 && k == 0 ? Z.TWO : Rationals.SINGLETON.sum(0, n, j -> new Q(Z.TWO.multiply(n).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(j), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k))), Z.TWO.multiply(n).subtract(j))).toZ());
  }
}
