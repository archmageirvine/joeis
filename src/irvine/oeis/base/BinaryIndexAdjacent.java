package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Adjacent sums or differences within the binary-index rows.
 * @author Gregory Morse
 */
public class BinaryIndexAdjacent extends AbstractSequence {

  private final boolean mSum;
  private Z mN = Z.ZERO;
  private int[] mIndices = new int[0];
  private int mPosition = 1;

  /**
   * Construct the sequence.
   * @param offset flat sequence offset
   * @param sum true for sums, false for differences
   */
  protected BinaryIndexAdjacent(final int offset, final boolean sum) {
    super(offset);
    mSum = sum;
  }

  @Override
  public Z next() {
    while (mPosition >= mIndices.length) {
      mN = mN.add(1);
      mIndices = BinaryIndexTransforms.indices(mN);
      mPosition = 1;
    }
    final int previous = mIndices[mPosition - 1];
    final int current = mIndices[mPosition++];
    return Z.valueOf(mSum ? (long) current + previous : current - previous);
  }
}
