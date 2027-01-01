package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A328460 Number of compositions of n with no part divisible by the next.
 * @author Gregory Morse
 */
public class A328460 extends Sequence0 {

  private final List<Z[]> mEnds = new ArrayList<>();
  private final List<Z> mTotals = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTotals.size();
    final Z[] row = new Z[n + 1];
    Z sum = Z.ONE;
    for (int k = 1; k < n; ++k) {
      // Exclude precisely the preceding parts divisible by k.
      final int r = n - k;
      Z count = mTotals.get(r);
      final Z[] prev = mEnds.get(r);
      for (int j = k; j <= r; j += k) {
        count = count.subtract(prev[j]);
      }
      row[k] = count;
      sum = sum.add(count);
    }
    row[n] = Z.ONE;
    mEnds.add(row);
    mTotals.add(sum);
    return sum;
  }
}
