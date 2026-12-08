package irvine.oeis;

import irvine.math.z.Z;

/**
 * Permutations containing a specified classical pattern.
 * @author Gregory Morse
 */
public class PermutationPatternContainment extends AbstractSequence {

  private final int[] mPattern;
  private int mN;

  /**
   * Construct the sequence, starting with permutations of the pattern length.
   * @param pattern pattern as successive ranks starting at 1
   */
  public PermutationPatternContainment(final String pattern) {
    super(pattern.length());
    mPattern = PermutationPatternDiagram.ranks(pattern);
    mN = pattern.length() - 1;
  }

  @Override
  public Z next() {
    return new PermutationPatternDiagram(++mN, mPattern, 0, 0).count(false);
  }
}
