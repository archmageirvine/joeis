package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001263;
import irvine.oeis.triangle.LambdaTable;

/**
 * A101975 Triangle read by rows: number of Dyck paths of semilength n with k peaks after the first return (0 &lt;= k &lt; n).
 * @author Gregory Morse
 */
public class A101975 extends LambdaTable {

  private static final A001263 NARAYANA = new A001263();

  /** Construct the sequence. */
  public A101975() {
    super(1, 1, n -> new Integer[] {0, n - 1}, (n, k) -> {
      if (k == 0) {
        return Functions.CATALAN.z(n - 1);
      }
      Z sum = Z.ZERO;
      for (int j = k; j < n; ++j) {
        sum = sum.add(NARAYANA.a(j, k).multiply(Functions.CATALAN.z(n - 1 - j)));
      }
      return sum;
    });
  }
}
