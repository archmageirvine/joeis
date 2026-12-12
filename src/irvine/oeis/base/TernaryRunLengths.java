package irvine.oeis.base;

import irvine.math.z.Z;

/**
 * Longest run lengths of the digits in a ternary expansion.
 * @author Gregory Morse
 */
public abstract class TernaryRunLengths extends RunsBaseSequence {

  private Z mN = Z.NEG_ONE;

  /** Construct the sequence. */
  protected TernaryRunLengths() {
    super(0);
    mBase = 3;
  }

  /**
   * Select the desired statistic.
   * @param lengths longest run lengths of 0, 1, and 2
   * @return selected statistic
   */
  protected abstract int select(int[] lengths);

  @Override
  public Z next() {
    mN = mN.add(1);
    final String digits = mN.toString(mBase);
    final int[] lengths = new int[mBase];
    int start = 0;
    for (final int run : getRunLengths(mN, mBase)) {
      final int digit = digits.charAt(start) - '0';
      lengths[digit] = Math.max(lengths[digit], run);
      start += run;
    }
    return Z.valueOf(select(lengths));
  }
}
