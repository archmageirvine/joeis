package irvine.oeis.a356;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A356743 Numbers k such that k and k+2 both have exactly 6 divisors.
 * @author Gregory Morse
 */
public class A356743 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mCounts = new SegmentedMultiplicativeSieve(BLOCK_SIZE + 2, (p, e) -> e + 1);
  private long mStart = 1 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mCounts.sieve(mStart, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      if (mCounts.value(k) == 6 && mCounts.value(k + 2) == 6) {
        return Z.valueOf(mStart + k);
      }
    }
  }

  /** Construct the sequence. */
  public A356743() {
    super();
  }
}
