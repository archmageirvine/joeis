package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A336524 Triangular array read by rows. T(n,k) is the number of unlabeled binary trees with n internal nodes and exactly k distinguished external nodes (leaves) for 0 &lt;= k &lt;= n+1 and n &gt;= 0.
 * @author Gregory Morse
 */
public class A336524 extends LambdaTable {

  /** Construct the sequence. */
  public A336524() {
    super(0, 1, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(2)
        .multiply(n).subtract(2), Z.valueOf(n).subtract(1))), n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
