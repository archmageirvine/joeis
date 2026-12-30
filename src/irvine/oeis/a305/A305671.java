package irvine.oeis.a305;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.util.DivisorSumSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicByteArray;

/**
 * A305671 Most common value of sigma (A000203) among all composites (A073255) up to composite(n) = A002808(n) inclusive, or 0 if there is a tie.
 * @author Gregory Morse
 */
public class A305671 extends Sequence1 {

  private static final int BLOCK = 1 << 14;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK);
  // Most sums occur only a few times. Store just the excess for frequent sums.
  private final DynamicByteArray mCounts = new DynamicByteArray();
  private final Map<Integer, Integer> mExcess = new HashMap<>();
  private long mStart = 4;
  private int mIndex = 0;
  private int mMax = 0;
  private int mMode = 0;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == 0) {
        mSieve.sieve(mStart);
        mStart += BLOCK;
      }
      final int k = mIndex;
      mIndex = (mIndex + 1) % BLOCK;
      if (mSieve.tau(k) > 2) {
        final int s = Math.toIntExact(mSieve.sigma(k));
        final int count = mCounts.get(s) == Byte.MAX_VALUE ? Byte.MAX_VALUE + mExcess.merge(s, 1, Integer::sum) : mCounts.increment(s);
        if (count > mMax) {
          mMax = count;
          mMode = s;
        } else if (count == mMax) {
          mMode = 0;
        }
        return Z.valueOf(mMode);
      }
    }
  }
}
