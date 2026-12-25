package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A305402 A number triangle T(n,k) read by rows for 0&lt;=k&lt;=n, related to the Taylor expansion of f(u, p) = (1/2)*(1+1/(sqrt(1-u^2)))*exp(p*sqrt(1-u^2)).
 * @author Gregory Morse
 */
public class A305402 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A305402() {
    super(0, 0, 0, (n, k) -> ((Z.valueOf(n).equals(Z.ZERO) && Z.valueOf(k).equals(Z.ZERO)) ? new Q(Z.ONE) : new Q(Z.NEG_ONE.pow(k)).multiply(new Q(Z.TWO).pow(Z.valueOf(k).subtract(n).add(1).longValueExact())).multiply(n).multiply(Functions.FACTORIAL.z(Z.TWO.multiply(n).subtract(k).subtract(1))).divide(Functions.FACTORIAL.z(k).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k))))).toZ());
  }
}
