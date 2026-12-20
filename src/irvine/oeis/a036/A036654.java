package irvine.oeis.a036;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a006.A006351;
import irvine.oeis.memory.MemorySequence;

/**
 * A036654 Triangle of series-parallel numbers.
 * @author Sean A. Irvine
 */
public class A036654 extends Sequence0 {

  private final MemorySequence mD = MemorySequence.cachedSequence(new A036655());
  private final Sequence mA = new A006351();
  private final ArrayList<Z[]> mRows = new ArrayList<>();
  private int mM = -1;

  {
    mRows.add(new Z[] {Z.ONE});
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    if (++mM == n) {
      // In exponential coefficients the derivative shifts the row by one.
      // Move the diagonal contribution k*T(n,k) to the left and solve backwards.
      final Z[] row = new Z[n + 1];
      row[n] = mA.next();
      for (int k = n - 1; k >= 0; --k) {
        Z sum = row[k + 1];
        for (int j = 1; j < n - k; ++j) {
          sum = sum.add(mRows.get(n - j)[k + 1].multiply(mD.a(j)));
        }
        row[k] = sum.divide(n - k);
      }
      mRows.add(row);
      mM = 0;
    }
    return mRows.get(mRows.size() - 1)[mM];
  }
}
