package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts Dyck paths with a prescribed number of occurrences of a fixed step pattern.
 * @author Gregory Morse
 */
public class DyckPathPatternSequence extends AbstractSequence {
  private final DyckPathPattern mCounter;
  private final int mOccurrences;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first semilength
   * @param pattern step pattern in U and D
   * @param occurrences prescribed number of occurrences
   */
  protected DyckPathPatternSequence(final int offset, final String pattern, final int occurrences) {
    super(offset);
    mN = offset - 1;
    mCounter = new DyckPathPattern(DyckPathPattern.binary(pattern), occurrences);
    mOccurrences = occurrences;
  }

  @Override
  public Z next() {
    return mCounter.count(++mN, mOccurrences);
  }
}
