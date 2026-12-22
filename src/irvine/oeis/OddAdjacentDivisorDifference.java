package irvine.oeis;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Positive integers with a prescribed positive odd increase in divisor count.
 * @author Gregory Morse
 */
public class OddAdjacentDivisorDifference extends Sequence1 {
  private static final int BLOCK_SIZE = 1 << 14;
  private final SegmentedMultiplicativeSieve mSquareCounts = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> 2 * e + 1);
  private final int mDelta;
  private long mStart = 2 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;
  private boolean mBeforeSquare = true;

  /**
   * Construct the sequence.
   * @param delta positive odd increase greater than one
   */
  public OddAdjacentDivisorDifference(final int delta) {
    mDelta = delta;
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mSquareCounts.sieve(mStart, 1);
        mIndex = 0;
      }
      final Z square = Z.valueOf(mStart + mIndex).square();
      final long count = mSquareCounts.value(mIndex);
      // Exactly one of the two arguments must have an odd divisor count, hence be a square.
      if (mBeforeSquare) {
        mBeforeSquare = false;
        if (count > mDelta + 1L) {
          final Z n = square.subtract(1);
          if (Functions.SIGMA0.l(n) == count - mDelta) {
            return n;
          }
        }
      }
      mBeforeSquare = true;
      ++mIndex;
      if (Functions.SIGMA0.l(square.add(1)) == count + mDelta) {
        return square;
      }
    }
  }
}
