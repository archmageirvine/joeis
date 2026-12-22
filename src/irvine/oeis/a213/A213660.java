package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A213660 Irregular triangle read by rows: T(n,k) is the number of dominating subsets with k vertices of the graph G(n) obtained by taking n copies of the cycle graph C_3 with a vertex in common.
 * @author Gregory Morse
 */
public class A213660 extends LambdaTable {

  /** Construct the sequence. */
  public A213660() {
    super(1, 1, r -> new Integer[] {1, 2 * r + 1}, (n, k) -> {
      final Q value = new Q(Z.valueOf(2)).pow(Z.valueOf(2).multiply(n).subtract(k).longValueExact())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(n)))
        .add(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(k).subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
