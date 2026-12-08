package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A279558 Number of length n inversion sequences avoiding the patterns 010, 120, and 210.
 * @author Gregory Morse
 */
public class A279558 extends Sequence0 {

  private Z[][] mLoose = {{Z.ZERO}};
  private Z[][] mTight = {{Z.ONE}};
  private Z[] mTotals = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    final Z[][] loose = new Z[mN][];
    final Z[][] tight = new Z[mN][];
    final Z[] totals = new Z[mN];
    Z total = Z.ZERO;
    // The row is the maximum M. The column encodes the second largest
    // distinct value s as s+1, with s=-1 if there is none. The least
    // permitted value is s or s+1 (loose or tight, respectively).
    for (int m = 0; m < mN; ++m) {
      loose[m] = new Z[m + 1];
      tight[m] = new Z[m + 1];
      final Z[] oldLo = m < mLoose.length ? mLoose[m] : null;
      final Z[] oldHi = m < mTight.length ? mTight[m] : null;
      Z prefix = Z.ZERO;
      Z sum = Z.ZERO;
      for (int k = 0; k <= m; ++k) {
        final Z lo = oldLo == null ? Z.ZERO : oldLo[k];
        final Z hi = oldHi == null ? Z.ZERO : oldHi[k];
        // Appending s<M is possible from all smaller second maxima
        // and from the loose state at s itself. It gives a loose state.
        loose[m][k] = k == 0 ? Z.ZERO : prefix.add(lo);
        // Repeating M tightens both states. Appending a new maximum
        // also gives a tight state with the old maximum as s.
        tight[m][k] = lo.add(hi).add(k == 0 ? Z.ZERO : mTotals[k - 1]);
        prefix = prefix.add(lo).add(hi);
        sum = sum.add(loose[m][k]).add(tight[m][k]);
      }
      totals[m] = sum;
      total = total.add(sum);
    }
    mLoose = loose;
    mTight = tight;
    mTotals = totals;
    return total;
  }
}
