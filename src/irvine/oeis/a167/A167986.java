package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A167986 Triangle T(n,k) = Number of k-cycles on the graph of an n-orthoplex. n&gt;=2, k&gt;=3.
 * @author Gregory Morse
 */
public class A167986 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A167986() {
    super(2, 2, 1, 3, n -> Math.toIntExact(2L * n), (n, k) -> Rationals.SINGLETON.sum(0, new Q(k, 2).floor().longValueExact(), j -> new Q(Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(j).multiply(2), Z.valueOf(k).subtract(Z.TWO.multiply(j)))).multiply(Z.ONE.shiftLeft(j)).multiply(Functions.FACTORIAL.z(Z.valueOf(k).subtract(j).subtract(1))), 2)).toZ());
  }
}
