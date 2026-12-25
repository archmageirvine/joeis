package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A177248 Triangle read by rows: T(n,k) is the number of permutations of [n] having k adjacent transpositions (0 &lt;= k &lt;= floor(n/2)). An adjacent transposition is a cycle of the form (i, i+1).
 * @author Gregory Morse
 */
public class A177248 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A177248() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 2), (n, k) -> Rationals.SINGLETON.sum(0, new Q(n, 2).floor().longValueExact(), j -> new Q(Z.NEG_ONE.pow(Z.valueOf(k).add(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k))).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(j))), Functions.FACTORIAL.z(j))).toZ());
  }
}
