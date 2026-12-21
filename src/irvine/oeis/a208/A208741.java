package irvine.oeis.a208;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A208741 Triangular array read by rows.  T(n,k) is the number of sets of exactly k distinct binary words with a total of n letters.
 * @author Gregory Morse
 */
public class A208741 extends Sequence1 {

  private final List<List<Z>> mRows = new ArrayList<>();
  private int mK = 1;

  /** Construct the sequence. */
  public A208741() {
    mRows.add(List.of(Z.ONE));
  }

  private void advance() {
    // Logarithmic derivative in y of the product of (1+y*x^i)^(2^i).
    final int n = mRows.size();
    final List<Z> row = new ArrayList<>();
    row.add(Z.ZERO);
    for (int k = 1; k <= n; ++k) {
      Z sum = Z.ZERO;
      for (int r = 1; r <= k; ++r) {
        for (int i = 1; i <= n / r; ++i) {
          final List<Z> prev = mRows.get(n - r * i);
          if (prev.size() <= k - r) {
            break;
          }
          final Z term = prev.get(k - r).shiftLeft(i);
          sum = (r & 1) == 1 ? sum.add(term) : sum.subtract(term);
        }
      }
      // Minimum total length increases strictly with cardinality.
      if (sum.isZero()) {
        break;
      }
      row.add(sum.divide(k));
    }
    mRows.add(row);
    mK = 1;
  }

  @Override
  public Z next() {
    if (mK == mRows.get(mRows.size() - 1).size()) {
      advance();
    }
    return mRows.get(mRows.size() - 1).get(mK++);
  }
}
