package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A168621 Triangle read by rows: T(n,0) = T(n,n) = 1 for n &gt;= 0, T(n,k) = ((n - 1)! + 1)*binomial(n, k) for 1 &lt;= k &lt;= n - 1, n &gt;= 2.
 * @author Gregory Morse
 */
public class A168621 extends PolynomialNumeratorRows {

  private static Z[] polynomial(final int n) {
    final Z[] row = binomial(n);
    if (n >= 2) {
      final Z scale = Functions.FACTORIAL.z(n - 1).add(1);
      for (int k = 1; k < n; ++k) {
        row[k] = row[k].multiply(scale);
      }
    }
    return row;
  }

  /** Construct the sequence. */
  public A168621() {
    super(0, 0, A168621::polynomial);
  }
}
