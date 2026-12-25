package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A281944 Triangle read by rows: T(n,k) (n&gt;=1, 3&lt;=k&lt;=n+2) is the number of k-sequences of balls colored with n colors such that exactly two balls are of a color seen previously in the sequence.
 * @author Gregory Morse
 */
public class A281944 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A281944() {
    super(1, 1, 3, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(k), Z.THREE).add(Functions.BINOMIAL.z(Z.valueOf(k), Z.FOUR).multiply(3)).multiply(Functions.FACTORIAL.z(n)), Functions.FACTORIAL.z(Z.valueOf(n).add(2).subtract(k))).toZ());
  }
}
