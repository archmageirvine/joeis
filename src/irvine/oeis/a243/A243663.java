package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A243663 Triangle read by rows: the reversed x = 1+q Narayana triangle at m=3.
 * @author Gregory Morse
 */
public class A243663 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A243663() {
    super(1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(4).multiply(n).add(1).subtract(k), Z.valueOf(n).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1))), n).toZ());
  }
}
