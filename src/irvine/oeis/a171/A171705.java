package irvine.oeis.a171;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A171705 The first n-fold intrinsically 6-palindromic number (represented in base ten).
 * @author Georg Fischer
 */
public class A171705 extends Sequence1 {

  private final boolean mOdd;
  private long mLo = 1;
  private long[] mValues = new long[256];
  private int mSize = 0;
  private int mPos = 0;
  private int mN = 0;
  private int mRecord = 0;
  private long mLeast = 0;

  protected A171705(final boolean odd) {
    mOdd = odd;
  }

  /** Construct the sequence. */
  public A171705() {
    this(false);
  }

  private void fill() {
    final long hi = Math.addExact(mLo, Math.min(mLo, 1L << 28));
    mSize = 0;
    for (long b = 2; ; ++b) {
      final long cube = b * b * b;
      final long first = mOdd ? cube : b * b;
      if (first > (hi - 1) / cube) {
        break;
      }
      // Each leading half (including the middle digit) determines one palindrome.
      final long end = Math.min(first * b, (hi - 1) / cube + 1);
      for (long h = Math.max(first, mLo / cube); h < end; ++h) {
        final long t = mOdd ? h / b : h;
        final long v = h * cube + (t % b * b + t / b % b) * b + t / (b * b);
        if (v >= mLo && v < hi) {
          if (mSize == mValues.length) {
            mValues = Arrays.copyOf(mValues, 2 * mSize);
          }
          mValues[mSize++] = v;
        }
      }
    }
    Arrays.sort(mValues, 0, mSize);
    mPos = 0;
    mLo = hi;
  }

  @Override
  public Z next() {
    ++mN;
    while (mRecord < mN) {
      while (mPos == mSize) {
        fill();
      }
      final int start = mPos;
      while (++mPos < mSize && mValues[mPos] == mValues[start]) {
        // Count distinct bases.
      }
      mRecord = mPos - start;
      mLeast = mValues[start];
    }
    return Z.valueOf(mLeast);
  }
}
