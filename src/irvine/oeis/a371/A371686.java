package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A371686 Triangle read by rows: T(n, k) = e * binomial(n, k) * Gamma(k + 1, 1).
 * @author Gregory Morse
 */
public class A371686 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A371686() {
    super(0, 0, 0, (n, k) -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(Z.valueOf(n).subtract(k))).multiply(Rationals.SINGLETON.sum(0, k, j -> new Q(1, Functions.FACTORIAL.z(j)))).toZ());
  }
}
