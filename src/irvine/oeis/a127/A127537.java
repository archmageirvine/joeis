package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A127537 Triangle read by rows: T(n,k) (n &gt;= 2, 1 &lt;= k &lt;= 2n-3) is the number of non-crossing connected graphs on n nodes on a circle, having k edges. Rows are indexed 2,3,4,...; columns are indexed 0,1,2,....
 * @author Gregory Morse
 */
public class A127537 extends LambdaTable {

  /** Construct the sequence. */
  public A127537() {
    super(2, 2, r -> new Integer[] {1, 2 * r - 3}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(3).multiply(n).subtract(3), Z.valueOf(n).add(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k).subtract(1), Z.valueOf(k).subtract(n).add(1))),
        Z.valueOf(n).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
