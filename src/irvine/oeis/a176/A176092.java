package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176092 Triangle, read by rows, T(n, k) = Sum_{j=0..k} (-1)^j*(n+k)!/((n-j)!*(k-j)!*j!).
 * @author Gregory Morse
 */
public class A176092 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176092() {
    super(0, 0, 0, (n, k) -> Rationals.SINGLETON.sum(0, k, j -> new Q(Z.NEG_ONE.pow(j).multiply(Functions.FACTORIAL.z(Z.valueOf(n).add(k))), Functions.FACTORIAL.z(Z.valueOf(n).subtract(j)).multiply(Functions.FACTORIAL.z(Z.valueOf(k).subtract(j))).multiply(Functions.FACTORIAL.z(j)))).toZ());
  }
}
