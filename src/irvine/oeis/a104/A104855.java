package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104855 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) is the number of three-dimensional lattice walks consisting of n unit steps, each in one of the six coordinate directions, starting at the origin, never going below the horizontal plane and having k vertical steps.
 * @author Gregory Morse
 */
public class A104855 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104855() {
    super(0, 0, 0, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(k), new Q(k, 2).ceiling()))).multiply(new Q(Z.valueOf(4)).pow(Z.valueOf(n).subtract(k).longValueExact())).toZ());
  }
}
