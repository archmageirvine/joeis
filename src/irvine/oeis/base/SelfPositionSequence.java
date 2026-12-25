package irvine.oeis.base;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Lexicographically earliest increasing list of designated digit positions in itself.
 * @author Gregory Morse
 */
public class SelfPositionSequence extends Sequence1 {
  private final int mBase;
  private final int mDigit;
  private final boolean mDisplayRadix;
  private final Deque<Z> mPending = new ArrayDeque<>();
  private final Deque<Z> mSeen = new ArrayDeque<>();
  private Z mLast = Z.ZERO;
  private Z mLength = Z.ZERO;

  /**
   * Choose the radix and the digit predicate.
   * @param base radix
   * @param digit selected digit, or -1 for every nonzero digit
   */
  protected SelfPositionSequence(final int base, final int digit) {
    this(base, digit, false);
  }

  /**
   * Choose the radix, predicate, and representation of the positions.
   * @param base radix
   * @param digit selected digit, or -1 for every nonzero digit
   * @param displayRadix whether to return the radix representation as decimal digits
   */
  protected SelfPositionSequence(final int base, final int digit, final boolean displayRadix) {
    mBase = base;
    mDigit = digit;
    mDisplayRadix = displayRadix;
  }

  private boolean matches(final int digit) {
    return mDigit < 0 ? digit != 0 : digit == mDigit;
  }

  private boolean compatible(final Z term) {
    final String word = term.toString(mBase);
    Z position = mLength;
    for (int j = 0; j < word.length(); ++j) {
      position = position.add(1);
      if (position.compareTo(term) <= 0
        && matches(Character.digit(word.charAt(j), mBase)) != (position.equals(term) || mPending.contains(position))) {
        return false;
      }
    }
    // A prescribed zero cannot be the leading digit of the next word.
    final Z next = position.add(1);
    return mDigit != 0 || !next.equals(term) && !mPending.contains(next);
  }

  private boolean fill(final char[] word, final String lower, final boolean tight, final int j) {
    if (j == word.length) {
      return true;
    }
    final boolean required = mPending.contains(mLength.add(j + 1L));
    final int minimum = tight ? Character.digit(lower.charAt(j), mBase) : j == 0 ? 1 : 0;
    for (int d = minimum; d < mBase; ++d) {
      if (matches(d) == required) {
        word[j] = Character.forDigit(d, mBase);
        if (fill(word, lower, tight && d == minimum, j + 1)) {
          return true;
        }
      }
    }
    return false;
  }

  private Z choose() {
    if (!mSeen.isEmpty()) {
      return mSeen.removeFirst();
    }
    if (mDigit < 0) {
      return mLength.add(1);
    }
    Z lower = mLast.max(mLength).add(1);
    for (int len = lower.toString(mBase).length(); ; ++len) {
      final Z top = Z.valueOf(mBase).pow(len);
      final Z end = mLength.add(len);
      // Candidates inside the appended word may mark their own position.
      while (lower.compareTo(top) < 0 && lower.compareTo(end) <= 0) {
        if (compatible(lower)) {
          return lower;
        }
        lower = lower.add(1);
      }
      if (mDigit != 0 || !mPending.contains(end.add(1))) {
        final Z start = lower.max(end.add(mDigit == 0 ? 2 : 1));
        if (start.compareTo(top) < 0) {
          final char[] word = new char[len];
          if (fill(word, start.toString(mBase), true, 0)) {
            return new Z(new String(word), mBase);
          }
        }
      }
      lower = top;
    }
  }

  @Override
  public Z next() {
    final Z term = choose();
    final String word = term.toString(mBase);
    for (int j = 0; j < word.length(); ++j) {
      mLength = mLength.add(1);
      if (!mPending.isEmpty() && mPending.peekFirst().equals(mLength)) {
        mPending.removeFirst();
      }
      if (mLength.compareTo(term) > 0 && matches(Character.digit(word.charAt(j), mBase))) {
        mSeen.addLast(mLength);
      }
    }
    if (term.compareTo(mLength) > 0) {
      mPending.addLast(term);
    }
    mLast = term;
    return mDisplayRadix ? new Z(word) : term;
  }
}
