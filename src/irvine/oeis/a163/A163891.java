package irvine.oeis.a163;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A163891 Positions where A163890 obtains distinct new values.
 * @author Gregory Morse
 */
public class A163891 extends Sequence0 {

  private final Set<Long> mSeen = new HashSet<>();
  private LongDynamicBooleanArray mVisited = new LongDynamicBooleanArray();
  private long mLo = 0;
  private long mHi = 1;
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      mN = mLo + mVisited.nextClearBit(mN - mLo);
      if (mN >= mHi) {
        mLo = mHi;
        mHi = Math.multiplyExact(mHi, 4);
        mVisited = new LongDynamicBooleanArray();
        mN = mLo - 1;
      } else if (mSeen.add(HilbertCycles.markOrbit(mN, mLo, mVisited))) {
        return Z.valueOf(mN);
      }
    }
  }
}
