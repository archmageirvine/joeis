package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Palindromes generated from halves that satisfy a digit-order condition.
 * @author Gregory Morse
 */
public class OrderedDigitPalindromes extends Sequence1 {

  /** Condition imposed on the left half, including any center. */
  protected enum Mode {
    /** Weakly increasing toward the center. */
    INCREASING,
    /** Weakly decreasing toward the center. */
    DECREASING,
    /** Strictly increasing toward the center. */
    STRICT,
    /** Weakly increasing sides, with the center below its neighbors. */
    VOLCANO,
    /** Constant sides, with a different center. */
    CONSTANT
  }

  private final Mode mMode;
  private int mLength = 0;
  private Iterator<Z> mPending = Collections.emptyIterator();

  /**
   * Construct the ordered palindromes.
   * @param mode condition on the half-word
   */
  protected OrderedDigitPalindromes(final Mode mode) {
    mMode = mode;
  }

  private boolean allowed(final int digit, final int previous, final boolean center) {
    switch (mMode) {
      case INCREASING:
        return digit >= previous;
      case DECREASING:
        return digit <= previous;
      case STRICT:
        return digit > previous;
      case VOLCANO:
        return center ? digit < previous : digit >= previous;
      case CONSTANT:
        return center ? digit != previous : digit == previous;
      default:
        throw new IllegalStateException();
    }
  }

  private void generate(final List<Z> values, final StringBuilder half, final int target, final int previous) {
    if (half.length() == target) {
      final String suffix = new StringBuilder(half.substring(0, mLength / 2)).reverse().toString();
      values.add(new Z(half + suffix));
      return;
    }
    final boolean center = (mLength & 1) != 0 && half.length() + 1 == target;
    for (int d = half.length() == 0 ? 1 : 0; d < 10; ++d) {
      if (previous < 0 || allowed(d, previous, center)) {
        half.append(d);
        generate(values, half, target, d);
        half.setLength(half.length() - 1);
      }
    }
  }

  @Override
  public Z next() {
    while (!mPending.hasNext()) {
      if (mMode == Mode.STRICT && mLength == 18) {
        return null;
      }
      ++mLength;
      if ((mMode == Mode.VOLCANO || mMode == Mode.CONSTANT) && mLength % 2 == 0
        || mMode == Mode.CONSTANT && mLength == 1) {
        continue;
      }
      final List<Z> values = new ArrayList<>();
      if (mLength == 1 && (mMode == Mode.STRICT || mMode == Mode.VOLCANO)) {
        values.add(Z.ZERO);
      }
      generate(values, new StringBuilder(), (mLength + 1) / 2, -1);
      mPending = values.iterator();
    }
    return mPending.next();
  }
}
