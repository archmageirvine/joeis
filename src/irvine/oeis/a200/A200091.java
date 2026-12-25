package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A200091 The number of ways of putting n labeled items into k labeled boxes so that each box receives at least 2 objects.
 * @author Gregory Morse
 */
public class A200091 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A200091() {
    super(2, 2, 1, 1, n -> Math.floorDiv(n, 2), (n, k) -> new Q(Functions.FACTORIAL.z(k)).multiply(Rationals.SINGLETON.sum(0, k, i -> new Q(Z.NEG_ONE.pow(i).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i)))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(i).longValueExact(), j -> new Q(Z.NEG_ONE.pow(j)).multiply(new Q(Z.valueOf(k).subtract(i).subtract(j)).pow(Z.valueOf(n).subtract(i).longValueExact())).divide(Functions.FACTORIAL.z(j).multiply(Functions.FACTORIAL.z(Z.valueOf(k).subtract(i).subtract(j)))))))).toZ());
  }
}
