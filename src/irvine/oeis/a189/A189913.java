package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A189913 Triangle read by rows: T(n,k) = binomial(n, k) * k! / (floor(k/2)! * floor((k+2)/2)!).
 * @author Gregory Morse
 */
public class A189913 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A189913() {
    super(0, 0, 0, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.FACTORIAL.z(k)), Functions.FACTORIAL.z(new Q(k, 2).floor()).multiply(Functions.FACTORIAL.z(new Q(Z.valueOf(k).add(2), 2).floor()))).toZ());
  }
}
