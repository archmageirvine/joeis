package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Lyndon factor statistics of successive binary words or prefixes of a sequence.
 * @author Gregory Morse
 */
public class LyndonFactorSequence extends AbstractSequence {

  /** Output associated with a factorization. */
  public enum Output {
    /** Number of factors. */
    COUNT,
    /** Length of the last factor. */
    LAST,
    /** Length of each factor. */
    LENGTHS
  }

  private final Sequence mSource;
  private final boolean mReverse;
  private final boolean mDual;
  private final Output mOutput;
  private long mN;
  private int[] mPrefix = new int[0];
  private int[] mLengths = new int[0];
  private int mPos = 0;
  private final boolean mDrop;

  /**
   * Construct the sequence for binary expansions.
   * @param offset sequence offset
   * @param start first integer
   * @param drop omit the leading bit
   * @param reverse read right to left
   * @param dual reverse the alphabet order
   * @param output statistic
   */
  protected LyndonFactorSequence(final int offset, final long start, final boolean drop, final boolean reverse, final boolean dual, final Output output) {
    super(offset);
    mSource = null;
    mN = start;
    mDrop = drop;
    mReverse = reverse;
    mDual = dual;
    mOutput = output;
  }

  /**
   * Construct the sequence for prefixes, starting at the given length.
   * @param offset sequence offset and initial prefix length
   * @param source sequence supplying letters
   * @param reverse read right to left
   * @param dual reverse the alphabet order
   * @param output statistic
   */
  protected LyndonFactorSequence(final int offset, final Sequence source, final boolean reverse, final boolean dual, final Output output) {
    super(offset);
    mSource = source;
    mN = offset;
    mDrop = false;
    mReverse = reverse;
    mDual = dual;
    mOutput = output;
  }

  /**
   * Factor the binary expansion of a positive integer.
   * @param n number to expand
   * @param drop omit the leading bit
   * @param reverse read right to left
   * @param dual reverse the alphabet order
   * @return ordered factor lengths
   */
  public static int[] binary(final long n, final boolean drop, final boolean reverse, final boolean dual) {
    final int size = Long.SIZE - Long.numberOfLeadingZeros(n) - (drop ? 1 : 0);
    final int[] word = new int[size];
    for (int k = 0; k < size; ++k) {
      word[reverse ? k : size - k - 1] = (int) ((n >>> k) & 1);
    }
    return CompositionLyndonCounts.lengths(word, dual);
  }

  private int[] factor() {
    if (mSource == null) {
      return binary(mN++, mDrop, mReverse, mDual);
    }
    if (mN++ != 0) {
      mPrefix = Arrays.copyOf(mPrefix, mPrefix.length + 1);
      mPrefix[mPrefix.length - 1] = mSource.next().intValueExact();
    }
    return CompositionLyndonCounts.lengths(mReverse ? CompositionParts.reverse(mPrefix) : mPrefix, mDual);
  }

  @Override
  public Z next() {
    while (mPos == mLengths.length) {
      mLengths = factor();
      mPos = 0;
      if (mOutput == Output.COUNT) {
        mPos = mLengths.length;
        return Z.valueOf(mPos);
      }
      if (mOutput == Output.LAST) {
        mPos = mLengths.length;
        return Z.valueOf(mLengths[mPos - 1]);
      }
    }
    return Z.valueOf(mLengths[mPos++]);
  }
}
