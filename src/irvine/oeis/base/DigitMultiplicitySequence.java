package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * Selects singleton or repeated decimal digits, preserving their order.
 * @author Gregory Morse
 */
public class DigitMultiplicitySequence extends Sequence0 implements DirectSequence {

  private final boolean mAdjacent;
  private final boolean mRepeated;
  private final Z mEmpty;
  private Z mN = Z.NEG_ONE;

  /**
   * Construct the digit filter.
   * @param adjacent determine repetition within a run rather than the whole number
   * @param repeated keep repeated digits rather than singleton digits
   * @param empty value to return when no digits remain
   */
  protected DigitMultiplicitySequence(final boolean adjacent, final boolean repeated, final Z empty) {
    mAdjacent = adjacent;
    mRepeated = repeated;
    mEmpty = empty;
  }

  /**
   * Select digits of the given integer without applying the filter a second time.
   * @param n nonnegative input
   * @param adjacent determine repetition within a run rather than the whole number
   * @param repeated keep repeated digits rather than singleton digits
   * @param empty value to return when no digits remain
   * @return the selected digits in their original order, or the empty value
   */
  public static Z select(final Z n, final boolean adjacent, final boolean repeated, final Z empty) {
    if (n.signum() < 0) {
      throw new IllegalArgumentException("Expected a nonnegative input");
    }
    final String s = n.toString();
    final int[] count = new int[10];
    if (!adjacent) {
      for (int k = 0; k < s.length(); ++k) {
        ++count[s.charAt(k) - '0'];
      }
    }
    final StringBuilder result = new StringBuilder(s.length());
    for (int k = 0; k < s.length(); ++k) {
      final char d = s.charAt(k);
      final boolean found = adjacent
        ? (k > 0 && s.charAt(k - 1) == d) || (k + 1 < s.length() && s.charAt(k + 1) == d)
        : count[d - '0'] > 1;
      if (found == repeated) {
        result.append(d);
      }
    }
    return result.length() == 0 ? empty : new Z(result.toString());
  }

  @Override
  public Z a(final Z n) {
    return select(n, mAdjacent, mRepeated, mEmpty);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
