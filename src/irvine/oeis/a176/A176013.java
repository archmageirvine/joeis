package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176013 Triangle, read by rows, T(n, k) = (-1)^n * n!/(k*k!) * binomial(n-1, k-1) * binomial(n, k-1).
 * @author Gregory Morse
 */
public class A176013 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176013() {
    super(1, 1, 1, (n, k) -> new Q(Z.NEG_ONE.pow(n).multiply(Functions.FACTORIAL.z(n)), Functions.FACTORIAL.z(k).multiply(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1))).toZ());
  }
}
