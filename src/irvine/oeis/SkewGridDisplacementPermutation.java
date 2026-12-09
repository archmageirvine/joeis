package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts bounded-displacement strip permutations in skew column order.
 * @author Gregory Morse
 */
public class SkewGridDisplacementPermutation extends AbstractSequence {

  private final SkewGridMatchingSweep mSweep;
  private int mLength;

  /**
   * Count permutations of successive rectangles with a fixed breadth.
   * @param offset sequence offset
   * @param breadth fixed dimension
   * @param length initial varying dimension
   * @param transpose whether the fixed dimension is the number of columns
   * @param shear slope of the sweep order
   * @param moves allowed (row, column) displacements
   */
  protected SkewGridDisplacementPermutation(final int offset, final int breadth, final int length, final boolean transpose, final int shear,
                                            final int[]... moves) {
    super(offset);
    final int[][] steps;
    if (transpose) {
      steps = new int[moves.length][];
      for (int k = 0; k < moves.length; ++k) {
        steps[k] = new int[] {moves[k][1], moves[k][0]};
      }
    } else {
      steps = moves;
    }
    mSweep = new SkewGridMatchingSweep(breadth, shear, steps);
    mLength = length;
  }

  @Override
  public Z next() {
    return mSweep.count(mLength++);
  }
}
