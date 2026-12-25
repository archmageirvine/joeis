package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328206 Starts of runs of 3 consecutive factorial base Niven numbers (A118363).
 * @author Gregory Morse
 */
public class A328206 extends Sequence1 {

  private long mBase;
  private long mHighSum;
  private long mNextHighSum = 1;
  private boolean mFirst = true;

  private void advanceBlock() {
    mBase += 6;
    mHighSum = mNextHighSum;
    ++mNextHighSum;
    long q = mBase / 6;
    for (long r = 4; q % r == r - 1; ++r) {
      q /= r;
      mNextHighSum -= r - 1;
    }
  }

  @Override
  public Z next() {
    while (true) {
      // The sums within each six-term block are s, s+1, s+1,
      // s+2, s+2, s+3. Starts at residues 0 through 3 contain a
      // consecutive pair with the same divisor > 1, except in block zero,
      // where 3 and 5 already fail.
      if (mFirst) {
        mFirst = false;
        if ((mBase + 4) % (mHighSum + 2) == 0
          && (mBase + 5) % (mHighSum + 3) == 0
          && (mBase + 6) % mNextHighSum == 0) {
          return Z.valueOf(mBase + 4);
        }
      }
      final long candidate = mBase + 5;
      final boolean valid = candidate % (mHighSum + 3) == 0
        && (mBase + 6) % mNextHighSum == 0
        && (mBase + 7) % (mNextHighSum + 1) == 0;
      advanceBlock();
      mFirst = true;
      if (valid) {
        return Z.valueOf(candidate);
      }
    }
  }
}
