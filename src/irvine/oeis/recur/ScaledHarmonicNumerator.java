package irvine.oeis.recur;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Numerator of Sum_{d=1..n-1} m^(n-d)/d.
 * @author Gregory Morse
 */
public class ScaledHarmonicNumerator extends Sequence1 {

  private final int mBase;
  private long mN = 0;
  private Q mSum = Q.ZERO;

  /**
   * Construct the sequence.
   * @param base the multiplier m
   */
  protected ScaledHarmonicNumerator(final int base) {
    mBase = base;
  }

  @Override
  public Z next() {
    if (mN > 0) {
      mSum = mSum.add(new Q(1, mN)).multiply(mBase);
    }
    ++mN;
    return mSum.num();
  }
}
