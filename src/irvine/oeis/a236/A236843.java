package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A236843 Triangle read by rows related to the Catalan transform of the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A236843 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A236843() {
    super(0, 0, 0, (n, k) -> new Q(1, 4).multiply(Z.SIX.multiply(k).add(5).subtract(Z.NEG_ONE.pow(k))).multiply(Functions.FACTORIAL.z(Z.TWO.multiply(n).subtract(new Q(k, 2).floor()))).divide(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)).multiply(Functions.FACTORIAL.z(new Q(Z.valueOf(k).add(1), 2).floor().add(n).add(1)))).toZ());
  }
}
