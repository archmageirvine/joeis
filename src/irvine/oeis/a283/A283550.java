package irvine.oeis.a283;

import java.util.BitSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A283550 Numbers that are not the sum of abundant numbers (not necessarily distinct).
 * @author Gregory Morse
 */
public class A283550 extends Sequence1 {

  private final BitSet mSums = new BitSet();
  private int mN = 0;
  private int mRun = 0;

  @Override
  public Z next() {
    // Twelve consecutive sums suffice, since 12 is itself abundant.
    while (mRun < 12) {
      ++mN;
      boolean found = Predicates.ABUNDANT.is(mN);
      for (int k = mSums.nextSetBit(1); !found && k >= 0 && k <= mN / 2; k = mSums.nextSetBit(k + 1)) {
        found = mSums.get(mN - k);
      }
      if (!found) {
        mRun = 0;
        return Z.valueOf(mN);
      }
      mSums.set(mN);
      ++mRun;
    }
    return null;
  }
}
