package irvine.oeis.base;

import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Replace each maximal run of the same digit by a word in the same base.
 * @author Gregory Morse
 */
public class DigitRunEditSequence extends RunsBaseSequence {

  private final Sequence mSource;
  private final BiFunction<Integer, Integer, String> mEdit;

  /**
   * Choose the source and edit rule.
   * @param offset sequence offset
   * @param source nonnegative input terms
   * @param base digit base, between 2 and 10
   * @param edit replacement word given the digit and run length
   */
  protected DigitRunEditSequence(final int offset, final Sequence source, final int base,
                                 final BiFunction<Integer, Integer, String> edit) {
    super(offset);
    mBase = base;
    mSource = source;
    mEdit = edit;
  }

  @Override
  public Z next() {
    final Z n = mSource.next();
    final String digits = n.toString(mBase);
    final StringBuilder output = new StringBuilder();
    int start = 0;
    for (final int length : getRunLengths(n, mBase)) {
      output.append(mEdit.apply(digits.charAt(start) - '0', length));
      start += length;
    }
    return output.length() == 0 ? Z.ZERO : new Z(output.toString(), mBase);
  }
}
