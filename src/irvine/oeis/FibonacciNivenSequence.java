package irvine.oeis;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;

/**
 * Starts of consecutive integers divisible by the number of their Fibonacci summands.
 * @author Gregory Morse
 */
public class FibonacciNivenSequence extends Sequence1 {

  /** Representation to test. */
  protected enum Mode { ORDINARY, DUAL, BOTH }

  private final Mode mMode;
  private final int mLength;
  private int mRun = 0;
  private long mN = 0;
  private long mOrdinary = 0;
  private long mDual = 0;
  private Z mLarge = null;

  /**
   * Construct the sequence.
   * @param mode representation to test
   * @param length length of the required consecutive pattern
   */
  protected FibonacciNivenSequence(final Mode mode, final int length) {
    mMode = mode;
    mLength = length;
  }

  // Increasing binary words with no adjacent ones have the order of the
  // ordinary representations. Those with no internal 00 give the dual order.
  static long successor(final long word, final boolean dual) {
    final int k = Long.numberOfTrailingZeros(~(dual ? word : word | (word >>> 1)));
    if (k >= Long.SIZE - 1) {
      return -1;
    }
    final long bit = 1L << k;
    return (word & -bit) + bit + (dual ? bit / 3 : 0);
  }

  private boolean extendRun(final boolean accepted) {
    mRun = accepted ? Math.min(mRun + 1, mLength) : 0;
    return mRun == mLength;
  }

  @Override
  public Z next() {
    final boolean ordinary = mMode != Mode.DUAL;
    final boolean dual = mMode != Mode.ORDINARY;
    final int shift = mLength - 1;
    while (mLarge == null) {
      final long a = ordinary ? successor(mOrdinary, false) : 0;
      final long b = dual ? successor(mDual, true) : 0;
      if (a < 0 || b < 0) {
        mLarge = Z.valueOf(mN);
      } else {
        mOrdinary = a;
        mDual = b;
        ++mN;
        if (extendRun((!ordinary || mN % Long.bitCount(a) == 0) && (!dual || mN % Long.bitCount(b) == 0))) {
          return Z.valueOf(mN - shift);
        }
      }
    }
    while (true) {
      mLarge = mLarge.add(1);
      if (extendRun((!ordinary || mLarge.mod(Zeckendorf.encode(mLarge).bitCount()) == 0)
        && (!dual || mLarge.mod(Zeckendorf.dual(mLarge).bitCount()) == 0))) {
        return mLarge.subtract(shift);
      }
    }
  }
}
