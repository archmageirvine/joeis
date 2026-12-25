package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A260323 Triangle read by rows: T(n,k) = logarithmic polynomial G_k^(n)(x) evaluated at x=-1.
 * @author Gregory Morse
 */
public class A260323 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A260323() {
    super(1, 1, 1, (n, k) -> (Z.valueOf(n).equals(Z.ZERO) ? new Q(Z.ONE) : ((Z.valueOf(k).compareTo(Z.valueOf(n).add(1)) > 0) ? new Q(Z.ZERO) : Rationals.SINGLETON.sum(1, new Q(n, k).floor().longValueExact(), j -> new Q(1, Functions.FACTORIAL.z(Z.valueOf(n).subtract(Z.valueOf(j).multiply(k)))).divide(j)))).multiply(Functions.FACTORIAL.z(n)).toZ());
  }
}
