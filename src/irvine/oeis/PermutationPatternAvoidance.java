package irvine.oeis;

import irvine.math.z.Z;

/**
 * Permutations avoiding a classical, vincular, or barred pattern.
 * @author Gregory Morse
 */
public class PermutationPatternAvoidance extends AbstractSequence {

  private final int[] mPattern;
  private final int mAdjacent;
  private final int mBarred;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first permutation length
   * @param pattern pattern as successive ranks starting at 1
   * @param adjacent mask of pairs of successive pattern letters that must be adjacent
   * @param barred mask of barred positions in the pattern
   */
  public PermutationPatternAvoidance(final int offset, final String pattern, final int adjacent, final int barred) {
    super(offset);
    mPattern = PermutationPatternDiagram.ranks(pattern);
    final int all = (1 << mPattern.length) - 1;
    if (offset < 0 || (adjacent & ~(all >>> 1)) != 0 || (barred & ~all) != 0 || barred == all || (adjacent != 0 && barred != 0)) {
      throw new IllegalArgumentException();
    }
    mAdjacent = adjacent;
    mBarred = barred;
    mN = offset - 1;
  }

  @Override
  public Z next() {
    return new PermutationPatternDiagram(++mN, mPattern, mAdjacent, mBarred).count(true);
  }
}
