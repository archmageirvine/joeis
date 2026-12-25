package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Runs of ranks of binary words divisible by the number of ones in the word.
 * @author Gregory Morse
 */
public class BinaryWordNivenRuns extends Sequence1 {

  /** Word language to enumerate in integer order. */
  protected enum Language {
    /** Words without 111, giving greedy tribonacci representations. */
    NO_TRIPLE_ONES,
    /** Words without 000 after the leading one, giving lazy tribonacci representations. */
    NO_TRIPLE_ZEROS,
    /** Words with even trailing zero count, giving Jacobsthal representations. */
    EVEN_TRAILING_ZEROS
  }

  private final Language mLanguage;
  private final int mLength;
  private long mWord;
  private long mIndex;
  private Z mLargeWord;
  private Z mLargeIndex;
  private int mRun;

  /**
   * Construct the start positions of qualifying runs.
   * @param language language of representations
   * @param length run length
   */
  protected BinaryWordNivenRuns(final Language language, final int length) {
    mLanguage = language;
    mLength = length;
  }

  private long successor(final long word) {
    switch (mLanguage) {
      case NO_TRIPLE_ONES:
        // The next free zero must not have two ones immediately to its left.
        final long greedyBit = Long.lowestOneBit(~(word | ((word >>> 1) & (word >>> 2))));
        return (word & -greedyBit) + greedyBit;
      case NO_TRIPLE_ZEROS:
        // After setting the rightmost zero, the least permitted suffix repeats 001.
        final long lazyBit = Long.lowestOneBit(~word);
        return (word & -lazyBit) + lazyBit + lazyBit / 7;
      default:
        final long n = word + 1;
        return n + (Long.numberOfTrailingZeros(n) & 1);
    }
  }

  private boolean allowed(final Z word) {
    switch (mLanguage) {
      case NO_TRIPLE_ONES:
        return word.and(word.shiftRight(1)).and(word.shiftRight(2)).isZero();
      case NO_TRIPLE_ZEROS:
        return word.or(word.shiftRight(1)).or(word.shiftRight(2)).bitCount() == word.bitLength();
      default:
        return (word.getLowestSetBit() & 1) == 0;
    }
  }

  private boolean accept(final boolean ok) {
    mRun = ok ? (mRun < mLength ? mRun + 1 : mLength) : 0;
    return mRun == mLength;
  }

  @Override
  public Z next() {
    while (mWord < 1L << 61) {
      mWord = successor(mWord);
      if (accept(++mIndex % Long.bitCount(mWord) == 0)) {
        return Z.valueOf(mIndex - mLength + 1);
      }
    }
    if (mLargeWord == null) {
      mLargeWord = Z.valueOf(mWord);
      mLargeIndex = Z.valueOf(mIndex);
    }
    while (true) {
      do {
        mLargeWord = mLargeWord.add(1);
      } while (!allowed(mLargeWord));
      mLargeIndex = mLargeIndex.add(1);
      if (accept(mLargeIndex.mod(mLargeWord.bitCount()) == 0)) {
        return mLargeIndex.add(1L - mLength);
      }
    }
  }
}
