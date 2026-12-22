package irvine.oeis.a277;

import irvine.factor.util.DivisorSumSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277273 Numbers k such that sigma(k) = sigma(k - d(k)).
 * @author Gregory Morse
 */
public class A277273 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(2 * BLOCK_SIZE);
  private long mStart = 1 - BLOCK_SIZE;
  private long mBase;
  private int mIndex;
  private int mEnd;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == mEnd) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mBase = Math.max(1, mStart - BLOCK_SIZE);
        mSieve.sieve(mBase);
        mIndex = (int) (mStart - mBase);
        mEnd = mIndex + BLOCK_SIZE;
      }
      final int k = mIndex++;
      final long n = mBase + k;
      final long shift = mSieve.tau(k);
      if (n > shift && (shift <= k ? mSieve.sigma((int) (k - shift)) == mSieve.sigma(k)
          : Functions.SIGMA1.z(n - shift).equals(Z.valueOf(mSieve.sigma(k))))) {
        return Z.valueOf(n);
      }
    }
  }

  /** Construct the sequence. */
  public A277273() {
    super();
  }
}
