package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.DivisorCountCache;
import irvine.oeis.Sequence1;

/**
 * Least starts of equal-divisor-count progressions with increasing step.
 * @author Gregory Morse
 */
class EquidivisorProgression extends Sequence1 {

  private final DivisorCountCache mTau = new DivisorCountCache();
  private final int mLength;
  private int mStep = 0;

  EquidivisorProgression(final int length) {
    mLength = length;
  }

  @Override
  public Z next() {
    ++mStep;
    for (int k = 1; true; ++k) {
      final int tau = mTau.count(k);
      int j = 1;
      while (j < mLength && tau == mTau.count(k + j * mStep)) {
        ++j;
      }
      if (j == mLength) {
        return Z.valueOf(k);
      }
    }
  }
}
