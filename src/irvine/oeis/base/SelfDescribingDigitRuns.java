package irvine.oeis.base;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Lexicographically first distinct lengths of non-delimiter digit runs
 * in the concatenation of the lengths themselves.
 * @author Gregory Morse
 */
public class SelfDescribingDigitRuns extends Sequence1 {

  private final int mDelimiter;
  private final Set<Z> mSeen = new HashSet<>();
  private final ArrayDeque<Z> mDelimiters = new ArrayDeque<>();
  private Z mPosition = Z.ZERO;
  private Z mLastDelimiter = Z.NEG_ONE;

  /**
   * Construct the sequence.
   * @param delimiter nonzero decimal delimiter digit
   */
  protected SelfDescribingDigitRuns(final int delimiter) {
    mDelimiter = delimiter;
  }

  private int minDigit(final boolean[] fixed, final int k) {
    if (fixed[k]) {
      return mDelimiter;
    }
    return k == 0 && fixed.length > 1 ? mDelimiter == 1 ? 2 : 1 : 0;
  }

  private boolean advance(final char[] digits, final boolean[] fixed) {
    for (int k = digits.length - 1; k >= 0; --k) {
      if (!fixed[k]) {
        int next = digits[k] - '0' + 1;
        if (next == mDelimiter) {
          ++next;
        }
        if (next <= 9) {
          digits[k] = (char) ('0' + next);
          return true;
        }
        digits[k] = (char) ('0' + minDigit(fixed, k));
      }
    }
    return false;
  }

  private Z accept(final Z value, final int length) {
    mSeen.add(value);
    mPosition = mPosition.add(length);
    mLastDelimiter = mLastDelimiter.add(value).add(1);
    mDelimiters.addLast(mLastDelimiter);
    while (mDelimiters.peekFirst().compareTo(mPosition) < 0) {
      mDelimiters.removeFirst();
    }
    return value;
  }

  @Override
  public Z next() {
    if (mSeen.isEmpty()) {
      // Zero needs a delimiter at its first digit; one also fails if it is itself the delimiter.
      return accept(mDelimiter == 1 ? Z.TWO : Z.ONE, 1);
    }
    for (int length = 1; ; ++length) {
      final boolean[] fixed = new boolean[length];
      final Z end = mPosition.add(length);
      for (final Z delimiter : mDelimiters) {
        if (delimiter.compareTo(end) >= 0) {
          break;
        }
        fixed[delimiter.subtract(mPosition).intValueExact()] = true;
      }
      final char[] digits = new char[length];
      for (int k = 0; k < length; ++k) {
        digits[k] = (char) ('0' + minDigit(fixed, k));
      }
      do {
        // After the first term, the new delimiter is beyond this term:
        // sum(a(i)+1) already exceeds the number of digits written.
        final Z value = new Z(new String(digits));
        if (!mSeen.contains(value)) {
          return accept(value, length);
        }
      } while (advance(digits, fixed));
    }
  }
}
