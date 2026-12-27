package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a075.A075774;

/**
 * A045736 Smallest positive integer requiring n syllables to pronounce in American English.
 * @author Gregory Morse
 */
public class A045736 extends Sequence1 {

  // A075774 uses the short scale through trillions. Each three-digit group
  // has at most nine syllables, plus two for a nonempty scale word.
  private final long[] mLeast = new long[1 + 9 + 4 * 11];
  private int mN = 0;

  /** Construct the sequence. */
  public A045736() {
    final A075774 syllables = new A075774();
    final long[] group = new long[10];
    for (int k = 1; k < 1000; ++k) {
      final int s = syllables.a(k).intValueExact();
      if (group[s] == 0) {
        group[s] = k;
      }
    }
    System.arraycopy(group, 0, mLeast, 0, group.length);
    long scale = 1;
    for (int level = 1; level <= 4; ++level) {
      scale *= 1000;
      for (int s = 9 + 11 * (level - 1); s >= 0; --s) {
        for (int k = 1; k < group.length; ++k) {
          final int t = s + k + 2;
          final long v = scale * group[k] + mLeast[s];
          if (mLeast[t] == 0 || v < mLeast[t]) {
            mLeast[t] = v;
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mLeast.length) {
      throw new UnsupportedOperationException();
    }
    return Z.valueOf(mLeast[mN]);
  }
}
