package irvine.oeis.a232;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A232435 Number T(n,k) of compositions of n with exactly k (possibly overlapping) occurrences of the consecutive pattern 111; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,n-2), read by rows.
 * @author Gregory Morse
 */
public class A232435 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[][]> mRepeat = new ArrayList<>();
  private final List<Z[][]> mSingle = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > Math.max(0, mN - 2)) {
      ++mN;
      mK = 0;
      final Z[] row = new Z[Math.max(1, mN - 1)];
      Arrays.fill(row, Z.ZERO);
      if (mN == 0) {
        row[0] = Z.ONE;
      }
      final Z[][] single = new Z[mN + 1][];
      final Z[][] repeat = new Z[mN + 1][];
      for (int d = 1; d <= mN; ++d) {
        final int n = mN - d;
        final Z[] prev = mRows.get(n);
        single[d] = prev.clone();
        repeat[d] = new Z[row.length];
        Arrays.fill(repeat[d], Z.ZERO);
        if (d <= n) {
          // A new triple is formed precisely when extending a run of length at least two.
          final Z[] s = mSingle.get(n)[d];
          final Z[] r = mRepeat.get(n)[d];
          for (int k = 0; k < prev.length; ++k) {
            if (k < s.length) {
              single[d][k] = single[d][k].subtract(s[k]);
              repeat[d][k] = repeat[d][k].add(s[k]);
            }
            single[d][k] = single[d][k].subtract(r[k]);
            if (!r[k].isZero()) {
              repeat[d][k + 1] = r[k];
            }
          }
        }
        for (int k = 0; k < row.length; ++k) {
          row[k] = row[k].add(repeat[d][k]);
          if (k < prev.length) {
            row[k] = row[k].add(single[d][k]);
          }
        }
      }
      mSingle.add(single);
      mRepeat.add(repeat);
      mRows.add(row);
    }
    return mRows.get(mN)[mK];
  }
}
