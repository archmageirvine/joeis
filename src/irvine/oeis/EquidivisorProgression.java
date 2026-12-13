package irvine.oeis;

import irvine.math.z.Z;

/**
 * Least starts of equal-divisor-count progressions with increasing step.
 * @author Gregory Morse
 */
public class EquidivisorProgression extends Sequence1 {

  private final DivisorCountCache mTau = new DivisorCountCache();
  private final int mLength;
  private int mStep = 0;

  protected EquidivisorProgression(final int length) {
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
