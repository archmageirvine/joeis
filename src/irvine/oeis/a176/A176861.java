package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176861 Triangle T(n, k) = (-1)^n*(k+1)!*(n-k+1)!*binomial(n+2, k+2)*binomial(n+2, n-k+2) read by rows.
 * @author Gregory Morse
 */
public class A176861 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176861() {
    super(0, 0, 0, (n, k) -> Z.NEG_ONE.pow(n).multiply(Functions.FACTORIAL.z(Z.valueOf(k).add(1))).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k).add(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.valueOf(k).add(2))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.valueOf(n).subtract(k).add(2))));
  }
}
