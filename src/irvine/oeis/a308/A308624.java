package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A308624 Triangle read by rows: T(n,k) = n!/((n mod k)!*(k-(n mod k))!*(ceiling(n/k)!^(n mod k))*(floor(n/k)!^(k-(n mod k)))), n &gt;= 1, n &gt;= k &gt;= 1, the number of ways of dividing n labeled items into k unlabeled boxes as evenly as possible.
 * @author Gregory Morse
 */
public class A308624 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A308624() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(n)).divide(new Q(Functions.FACTORIAL.z(Z.valueOf(n).mod(Z.valueOf(k))).multiply(Functions.FACTORIAL.z(Z.valueOf(k).subtract(Z.valueOf(n).mod(Z.valueOf(k)))))).multiply(new Q(Functions.FACTORIAL.z(new Q(n, k).ceiling())).pow(Z.valueOf(n).mod(Z.valueOf(k)).longValueExact())).multiply(new Q(Functions.FACTORIAL.z(new Q(n, k).floor())).pow(Z.valueOf(k).subtract(Z.valueOf(n).mod(Z.valueOf(k))).longValueExact()))).toZ());
  }
}
