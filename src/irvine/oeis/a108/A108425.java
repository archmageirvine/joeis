package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A108425 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1),U=(1,2), or d=(1,-1) and have k peaks (i.e., ud and Ud's).
 * @author Gregory Morse
 */
public class A108425 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A108425() {
    super(1, 1, 1, (n, k) -> new Q(1, n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(), j -> new Q(Z.TWO).pow(Z.valueOf(n).subtract(j).longValueExact()).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1).subtract(j))))).toZ());
  }
}
