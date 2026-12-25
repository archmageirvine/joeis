package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Hofstadter recurrences that stop when the next term would not refer strictly backward.
 * @author Gregory Morse
 */
public class FiniteHofstadterSequence extends Sequence1 {

  private final List<Z> mValues = new ArrayList<>();
  private final int mBase;
  private final int mRamp;
  private final int mOrder;
  private int mN;
  private boolean mDone;

  /**
   * Construct the order-two recurrence using positive seeds and zero before the seeds.
   * @param start index of the first seed
   * @param seeds initial consecutive terms
   */
  public FiniteHofstadterSequence(final int start, final long... seeds) {
    mBase = start;
    mRamp = 0;
    mOrder = 2;
    for (final long seed : seeds) {
      mValues.add(Z.valueOf(seed));
    }
  }

  /**
   * Construct the order-three recurrence with a ramp before index one.
   * @param ramp value at index zero
   */
  public FiniteHofstadterSequence(final int ramp) {
    mBase = 1;
    mRamp = ramp;
    mOrder = 3;
  }

  private Z get(final long n) {
    return n < mBase ? Z.valueOf(Math.max(0, n + mRamp)) : mValues.get(Math.toIntExact(n - mBase));
  }

  @Override
  public Z next() {
    if (mDone) {
      return null;
    }
    ++mN;
    while (mN - mBase >= mValues.size()) {
      final int n = mBase + mValues.size();
      Z total = Z.ZERO;
      for (int k = 1; k <= mOrder; ++k) {
        final Z lag = get(n - (long) k);
        if (lag.signum() <= 0) {
          mDone = true;
          return null;
        }
        total = total.add(get(n - lag.longValueExact()));
      }
      mValues.add(total);
    }
    return get(mN);
  }
}
