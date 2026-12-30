package irvine.oeis.a360;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A360634 Number T(n,k) of sets of nonempty words over binary alphabet with a total of n letters of which k are the first letter; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A360634 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final boolean mDistinct;
  private final int mLimit;
  private int mK = 0;

  protected A360634(final boolean distinct, final int limit) {
    mDistinct = distinct;
    mLimit = limit;
  }

  /** Construct the sequence. */
  public A360634() {
    this(true, Integer.MAX_VALUE);
  }

  protected Z[] nextRow() {
    final int n = mRows.size();
    final int end = Math.min(n, mLimit);
    final Z[] row = new Z[end + 1];
    if (n == 0) {
      row[0] = Z.ONE;
    } else {
      Arrays.fill(row, Z.ZERO);
      final Z[] t = new Z[end + 1];
      for (int d = 1; d <= n; ++d) {
        // Logarithmic derivative of the Euler product. Evaluate the sum
        // of i * row(n-i*d) * (1+x^d)^i by Horner's rule.
        Arrays.fill(t, Z.ZERO);
        for (int i = n / d; i >= 1; --i) {
          final Z[] prev = mRows.get(n - i * d);
          for (int k = 0; k < prev.length; ++k) {
            t[k] = t[k].add(prev[k].multiply(i));
          }
          for (int k = Math.min(end, n - (i - 1) * d); k >= d; --k) {
            t[k] = t[k].add(t[k - d]);
          }
        }
        for (int k = 0; k <= end; ++k) {
          row[k] = mDistinct && (d & 1) == 0 ? row[k].subtract(t[k]) : row[k].add(t[k]);
        }
      }
      for (int k = 0; k <= end; ++k) {
        row[k] = row[k].divide(n);
      }
    }
    mRows.add(row);
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRows.size()) {
      nextRow();
      mK = 0;
    }
    return mRows.get(mRows.size() - 1)[mK++];
  }
}
