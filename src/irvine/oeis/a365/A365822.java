package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.DigitEdits;

/**
 * A365822 List the positive integers but erase commas between terms if the digits just before and just after the comma have the same parity.
 * @author Gregory Morse
 */
public class A365822 extends Sequence1 {

  private final boolean mSame;
  private long mNext = 1;

  /**
   * Construct the concatenation sequence.
   * @param same merge equal-parity borders
   */
  protected A365822(final boolean same) {
    mSame = same;
  }

  /** Construct the sequence. */
  public A365822() {
    this(true);
  }

  @Override
  public Z next() {
    final StringBuilder result = new StringBuilder().append(mNext++);
    while (true) {
      final String following = Long.toString(mNext);
      if ((((result.charAt(result.length() - 1) ^ following.charAt(0)) & 1) == 0) != mSame) {
        return DigitEdits.number(result);
      }
      result.append(following);
      ++mNext;
    }
  }
}
