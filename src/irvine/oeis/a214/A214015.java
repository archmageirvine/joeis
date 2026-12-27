package irvine.oeis.a214;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A214015 Number of permutations A(n,k) in S_n with longest increasing subsequence of length &lt;= k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214015 extends BaseTriangle {

  private final List<Z[]> mRows = new ArrayList<>();

  /** Construct the sequence. */
  public A214015() {
    super(0, 0, 0);
    mRows.add(new Z[] {Z.ONE});
  }

  private Z getCount(final int n, final int k) {
    return mRows.get(n)[Math.min(k, n)];
  }

  // Specialize the Toda recurrence of A321316 to unrestricted height.
  // This reduces the number of counts stored through n from cubic to quadratic.
  private void advance() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    Z bin = Z.ONE;
    for (int i = 0; i < n; ++i) {
      final Z coeff = bin.square();
      final Z next = bin.multiply(n - 1 - i).divide(i + 1);
      final Z diff = bin.subtract(next).square();
      for (int k = 1; k <= n; ++k) {
        row[k] = row[k].add(coeff.multiply(getCount(i, k - 1)).multiply(getCount(n - 1 - i, k + 1)));
        if (2 * (i + 1) < n) {
          row[k] = row[k].subtract(diff.multiply(getCount(i + 1, k)).multiply(getCount(n - 1 - i, k)));
        }
      }
      bin = next;
    }
    mRows.add(row);
  }

  /**
   * Count permutations on n letters with no increasing subsequence longer than k.
   * @param n number of letters
   * @param k maximum length
   * @return number of permutations
   */
  public Z bounded(final int n, final int k) {
    if (k < 0) {
      return Z.ZERO;
    }
    while (mRows.size() <= n) {
      advance();
    }
    return getCount(n, k);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return bounded(k, n - k);
  }
}
