package irvine.oeis;

import irvine.math.z.Z;

/**
 * Greedy selection from decimal leading-digit classes.
 * @author Gregory Morse
 */
public abstract class GreedyLeadingDigitSequence extends AbstractSequence {

  /** Mask allowing every leading digit. */
  protected static final int ALL_DIGITS = (1 << 10) - 1;

  private final Z[] mHead = new Z[10];
  private final Z[] mPower = new Z[10];
  private final int mMinLast;
  private final int mMaxLast;
  private Z mIndex;
  private Z mPrevious;
  private int mPreviousLeading;

  /**
   * Construct the sequence, with no restriction on the final digit.
   * @param offset 0 for nonnegative candidates or 1 for positive candidates
   */
  protected GreedyLeadingDigitSequence(final int offset) {
    this(offset, 0, 9);
  }

  /**
   * Construct the sequence.
   * @param offset 0 for nonnegative candidates or 1 for positive candidates
   * @param minLast smallest allowed final digit
   * @param maxLast largest allowed final digit
   */
  protected GreedyLeadingDigitSequence(final int offset, final int minLast, final int maxLast) {
    super(offset);
    if ((offset != 0 && offset != 1) || minLast < 0 || maxLast > 9 || minLast > maxLast) {
      throw new IllegalArgumentException();
    }
    mIndex = Z.valueOf(offset - 1);
    mMinLast = minLast;
    mMaxLast = maxLast;
    if (offset == 0 && minLast == 0) {
      mHead[0] = Z.ZERO;
    }
    for (int d = 1; d < mHead.length; ++d) {
      mHead[d] = Z.valueOf(d);
      mPower[d] = Z.ONE;
      skipInvalidEndings(d);
    }
  }

  /**
   * Return the mask of leading digits permitted at this step.
   * @return bit mask indexed by leading digit
   */
  protected abstract int allowedDigits();

  /**
   * Current sequence index, including during selection of the next term.
   * @return current index
   */
  protected final Z index() {
    return mIndex;
  }

  /**
   * Previous term, or null before the first term.
   * @return previous term
   */
  protected final Z previous() {
    return mPrevious;
  }

  /**
   * Leading digit of the previous term.
   * @return previous leading digit, or zero before the first term
   */
  protected final int previousLeadingDigit() {
    return mPreviousLeading;
  }

  private void advance(final int d) {
    final Z next = mHead[d].add(1);
    // A leading-digit class comes in blocks [d*10^k, (d+1)*10^k).
    if (next.equals(mPower[d].multiply(d + 1))) {
      mPower[d] = mPower[d].multiply(10);
      mHead[d] = mPower[d].multiply(d);
    } else {
      mHead[d] = next;
    }
  }

  private void skipInvalidEndings(final int d) {
    long last = mHead[d].mod(10);
    while (last < mMinLast || last > mMaxLast) {
      advance(d);
      last = mHead[d].mod(10);
    }
  }

  @Override
  public Z next() {
    mIndex = mIndex.add(1);
    final int allowed = allowedDigits();
    int least = -1;
    for (int d = 0; d < mHead.length; ++d) {
      if ((allowed & (1 << d)) != 0 && mHead[d] != null && (least < 0 || mHead[d].compareTo(mHead[least]) < 0)) {
        least = d;
      }
    }
    if (least < 0) {
      return null;
    }
    mPrevious = mHead[least];
    mPreviousLeading = least;
    if (least == 0) {
      mHead[0] = null;
    } else {
      advance(least);
      skipInvalidEndings(least);
    }
    return mPrevious;
  }
}
