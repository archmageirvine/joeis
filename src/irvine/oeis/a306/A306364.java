package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A306364 Triangular array of the number of binary, rooted, leaf-labeled tree topologies with n leaves and k cherries, n &gt;= 2, 1 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A306364 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A306364() {
    super(2, 2, 1, 1, n -> Math.floorDiv(n, 2), (n, k) -> new Q(Functions.FACTORIAL.z(n).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(2))), Z.TWO.pow(Z.TWO.multiply(k).subtract(1)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(Z.TWO.multiply(k)))).multiply(Functions.FACTORIAL.z(k)).multiply(Functions.FACTORIAL.z(Z.valueOf(k).subtract(1)))).toZ());
  }
}
