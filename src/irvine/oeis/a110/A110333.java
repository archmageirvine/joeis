package irvine.oeis.a110;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A110333 Triangle read by rows: T(n,k) (n,k&gt;=0) = number of peakless Motzkin paths of length n having k valleys (i.e., (1,-1) followed by (1,1)) at level zero (can be easily translated into RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A110333 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z> mTotals = new ArrayList<>();
  private int mK = 0;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mK > Math.max(0, mN / 3 - 1)) {
      mK = 0;
      ++mN;
      final Z[] row = new Z[Math.max(1, mN / 3)];
      Arrays.fill(row, Z.ZERO);
      if (mN == 0) {
        row[0] = Z.ONE;
      } else {
        System.arraycopy(mRows.get(mN - 1), 0, row, 0, mRows.get(mN - 1).length);
      }
      // Append a primitive arch. A previous arch creates a ground valley.
      for (int j = 0; j <= mN - 3; ++j) {
        final Z inside = mTotals.get(mN - j - 2);
        final Z[] prev = mRows.get(j);
        for (int k = 0; k < prev.length; ++k) {
          final Z flat = j == 0 ? Z.ONE : k < mRows.get(j - 1).length ? mRows.get(j - 1)[k] : Z.ZERO;
          row[k] = row[k].add(flat.multiply(inside));
          if (j >= 3) {
            row[k + 1] = row[k + 1].add(prev[k].subtract(flat).multiply(inside));
          }
        }
      }
      mRows.add(row);
      mTotals.add(Arrays.stream(row).reduce(Z.ZERO, Z::add));
    }
    return mRows.get(mN)[mK];
  }
}
