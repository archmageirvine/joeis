package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A335109 Triangle read by rows: T(n,k) is the number of permutations of length n with each cycle of the permutation containing only elements that are identical (mod k), where 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A335109 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A335109() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(new Q(n, k).ceiling())).pow(Z.valueOf(n).mod(Z.valueOf(k)).longValueExact()).multiply(new Q(Functions.FACTORIAL.z(new Q(n, k).floor())).pow(Z.valueOf(k).subtract(Z.valueOf(n).mod(Z.valueOf(k))).longValueExact())).toZ());
  }
}
