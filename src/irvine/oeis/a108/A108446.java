package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A108446 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1), U=(1,2), or d=(1,-1) and have k peaks of the form ud.
 * @author Gregory Morse
 */
public class A108446 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A108446() {
    super(0, 0, 0, (n, k) -> n == 0 && k == 0 ? Z.ONE : new Q(1, n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(), j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(j)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(j).add(n), Z.valueOf(k).add(j).subtract(1))))).toZ());
  }
}
