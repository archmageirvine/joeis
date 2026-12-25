package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333428 Starts of runs of 3 consecutive primorial base Niven numbers (A333426).
 * @author Gregory Morse
 */
public class A333428 extends Sequence1 {

  private long mBase;
  private long mHighSum;
  private long mNextHighSum = 1;
  private boolean mFirst = true;

  private void advanceBlock() {
    mBase += 6;
    mHighSum = mNextHighSum;
    ++mNextHighSum;
    long q = mBase / 6;
    for (long j = 3; ; ++j) {
      final long r = Functions.PRIME.l(j);
      if (q % r != r - 1) {
        return;
      }
      q /= r;
      mNextHighSum -= r - 1;
    }
  }

  @Override
  public Z next() {
    while (true) {
      // The first two radices are 2 and 3. As in factorial base,
      // the only possible starts have residues 4 and 5 modulo 6.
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
