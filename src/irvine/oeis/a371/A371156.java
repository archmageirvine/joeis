package irvine.oeis.a371;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001615;

/**
 * A371156 Length of the longest subsequence of 1, ..., n on which the Dedekind psi function (A001615) is nondecreasing.
 * @author Gregory Morse
 */
public class A371156 extends Sequence1 {

  private final Sequence mPsi = new A001615();
  private final List<Z> mTails = new ArrayList<>();

  @Override
  public Z next() {
    final Z v = mPsi.next();
    int lo = 0;
    int hi = mTails.size();
    while (lo < hi) {
      final int mid = lo + (hi - lo) / 2;
      if (mTails.get(mid).compareTo(v) <= 0) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    // Position lo stores the least possible last term at length lo+1.
    if (lo == mTails.size()) {
      mTails.add(v);
    } else {
      mTails.set(lo, v);
    }
    return Z.valueOf(mTails.size());
  }
}
