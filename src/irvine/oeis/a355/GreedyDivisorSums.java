package irvine.oeis.a355;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000005;

/**
 * Select the least unused positive integer with a prescribed divisor count.
 * @author Gregory Morse
 */
class GreedyDivisorSums extends Sequence1 {

  private final Map<Z, TreeSet<Z>> mWaiting = new HashMap<>();
  private final A000005 mTau = new A000005();
  private final boolean mExcludeSum;
  private int mN = 0;
  private Z mLastScanned;
  private Z mBefore = Z.ONE;
  private Z mPrevious;

  GreedyDivisorSums(final int second, final boolean excludeSum) {
    mExcludeSum = excludeSum;
    mPrevious = Z.valueOf(second);
    mLastScanned = mPrevious;
  }

  @Override
  public Z next() {
    if (++mN <= 2) {
      return mN == 1 ? mBefore : mPrevious;
    }
    final Z sum = mBefore.add(mPrevious);
    final Z tau = mTau.a(sum);
    final TreeSet<Z> next = mWaiting.computeIfAbsent(tau, k -> new TreeSet<>());
    while (next.isEmpty() || mExcludeSum && next.size() == 1 && next.contains(sum)) {
      mLastScanned = mLastScanned.add(1);
      mWaiting.computeIfAbsent(mTau.a(mLastScanned), k -> new TreeSet<>()).add(mLastScanned);
    }
    Z value = next.first();
    if (mExcludeSum && value.equals(sum)) {
      value = next.higher(value);
    }
    next.remove(value);
    mBefore = mPrevious;
    mPrevious = value;
    return value;
  }
}
