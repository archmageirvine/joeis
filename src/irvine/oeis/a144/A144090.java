package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A144090 Triangle read by rows: T(n,k) is the number of partial bijections (or subpermutations) of an n-element set of height k (height(alpha) = |Im(alpha)|) and with exactly 1 fixed point.
 * @author Gregory Morse
 */
public class A144090 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A144090() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(Z.valueOf(n).subtract(k))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(), m -> new Q(Z.NEG_ONE.pow(m), Functions.FACTORIAL.z(m)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1).subtract(m), Z.valueOf(k).subtract(1).subtract(m))))).toZ());
  }
}
