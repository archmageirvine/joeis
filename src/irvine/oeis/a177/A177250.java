package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A177250 Triangle read by rows: T(n,k) is the number of permutations of [n] having k adjacent 3-cycles (0 &lt;= k &lt;= floor(n/3)), i.e., having k cycles of the form (i, i+1, i+2).
 * @author Gregory Morse
 */
public class A177250 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A177250() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 3), (n, k) -> Rationals.SINGLETON.sum(0, new Q(n, 3).floor().longValueExact(), j -> new Q(Z.NEG_ONE.pow(Z.valueOf(k).add(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k))).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(Z.TWO.multiply(j)))), Functions.FACTORIAL.z(j))).toZ());
  }
}
