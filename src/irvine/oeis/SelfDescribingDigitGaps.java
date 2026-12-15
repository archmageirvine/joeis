package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Lexicographically first sequence of distinct numbers describing the gaps
 * between occurrences of a specified digit in their concatenation.
 * @author Gregory Morse
 */
public class SelfDescribingDigitGaps extends Sequence1 {

  private final char mDigit;
  private final List<Z> mTerms = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ZERO;
  private int mIndex = 0;
  private Z mRemaining = null;

  /**
   * Construct the sequence.
   * @param digit digit separating the gaps
   */
  public SelfDescribingDigitGaps(final int digit) {
    mDigit = Character.forDigit(digit, 10);
  }

  private boolean accept(final Z candidate) {
    int index = mIndex;
    Z remaining = mRemaining;
    final String digits = candidate.toString();
    for (int k = 0; k < digits.length(); ++k) {
      if (digits.charAt(k) == mDigit) {
        if (remaining != null && !remaining.isZero()) {
          return false;
        }
        // In the zero case the last zero in 1, 0, 100 starts gap 100 itself.
        remaining = index == mTerms.size() ? candidate : mTerms.get(index);
        ++index;
      } else if (remaining != null) {
        if (remaining.isZero()) {
          return false;
        }
        remaining = remaining.subtract(1);
      }
    }
    // Once 0 has occurred, no unused number can start with zero.
    if (mDigit == '0' && Z.ZERO.equals(remaining)) {
      return false;
    }
    mIndex = index;
    mRemaining = remaining;
    return true;
  }

  @Override
  public Z next() {
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    Z candidate = mTerms.isEmpty() && mDigit == '0' ? Z.ONE : mLeast;
    while (mUsed.contains(candidate) || !accept(candidate)) {
      candidate = candidate.add(1);
    }
    mTerms.add(candidate);
    mUsed.add(candidate);
    return candidate;
  }
}
