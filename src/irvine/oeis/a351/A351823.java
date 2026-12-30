package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A351823 Triangular array read by rows. T(n,k) is the number of sets of lists (as in A000262(n)) with exactly k size 2 lists, n &gt;= 0, 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A351823 extends BaseTriangle {

  /** Construct the sequence. */
  public A351823() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Choose the list containing label 1 and its position in that list.
    Z sum = Z.ZERO;
    Z choices = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      final int left = k - (j == 2 ? 1 : 0);
      if (left >= 0 && 2 * left <= n - j) {
        sum = sum.add(choices.multiply(j).multiply(get(n - j, left)));
      }
      choices = choices.multiply(n - j);
    }
    return sum;
  }
}
