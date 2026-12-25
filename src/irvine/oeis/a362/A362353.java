package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A362353 Triangle read by rows: T(n,k) = (-1)^(n-k)*binomial(n, k)*(k+3)^n, for n &gt;= 0, and k = 0,1, ..., n. Coefficients of certain Sidi polynomials.
 * @author Gregory Morse
 */
public class A362353 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A362353() {
    super(0, 0, 0, (n, k) -> Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Z.valueOf(k).add(3).pow(n)));
  }
}
