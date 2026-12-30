package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A377094 Inverse permutation to A377093.
 * @author Gregory Morse
 */
public class A377094 extends Sequence1 {

  private long[] mPositions = new long[1];
  private int mN = 0;

  private void extend() {
    mPositions = new long[Math.multiplyExact(2, mPositions.length)];
    long offset = 0;
    for (int step = 1; step < mPositions.length; ++step) {
      if (mPositions[step] == 0) {
        // Larger multiples cannot affect any earlier position in this row.
        int count = 0;
        for (long m = step; m < mPositions.length && count < step; m += step) {
          if (mPositions[(int) m] == 0) {
            mPositions[(int) m] = offset + ++count;
          }
        }
        offset += step;
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mPositions.length) {
      extend();
    }
    return Z.valueOf(mPositions[mN]);
  }
}
