package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A213657 Irregular triangle read by rows: T(n,k) is the number of dominating subsets with k vertices of the graph G(n) consisting of an edge ab, n vertices c_1, c_2, ..., c_n, and 2n edges ac_i, bc_i (i=1..n). (n triangles with a common edge).
 * @author Gregory Morse
 */
public class A213657 extends LambdaTable {

  /** Construct the sequence. */
  public A213657() {
    super(1, 1, r -> new Integer[] {1, r + 2}, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.valueOf(n).add(1).multiply(Z.valueOf(n).add(2)),
        2) : new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1)).multiply(2)
        .add(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(2))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
