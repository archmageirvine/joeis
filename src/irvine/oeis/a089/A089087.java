package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A089087 Triangular array of coefficients multiplied by n! of polynomials in e. These give the expected number of trials needed for the sum of uniform random variables from the interval [0,1] to exceed n+1.
 * @author Gregory Morse
 */
public class A089087 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A089087() {
    super(0, 0, 0, (n, k) -> new Q(Z.NEG_ONE.pow(k).multiply(Functions.FACTORIAL.z(n)).multiply(Z.valueOf(n).add(1).subtract(k).pow(k)), Functions.FACTORIAL.z(k)).toZ());
  }
}
