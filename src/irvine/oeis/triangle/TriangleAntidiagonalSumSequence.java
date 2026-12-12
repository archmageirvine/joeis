package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Sums on lines r+c=n of a lower triangle read by rows.
 * @author Gregory Morse
 */
public class TriangleAntidiagonalSumSequence extends AbstractSequence {

  private final Sequence mTriangle;
  private final List<Z> mPending = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the antidiagonal sums.
   * @param offset first sequence index
   * @param triangle underlying row-by-row triangle
   */
  protected TriangleAntidiagonalSumSequence(final int offset, final Sequence triangle) {
    super(offset);
    mTriangle = triangle;
  }

  @Override
  public Z next() {
    ++mN;
    // At this point no row below mN can contribute to index mN.
    for (int k = 0; k <= mN; ++k) {
      final int index = mN + k;
      final Z value = mTriangle.next();
      if (index >= mPending.size()) {
        mPending.add(value);
      } else {
        mPending.set(index, mPending.get(index).add(value));
      }
    }
    return mPending.set(mN, Z.ZERO);
  }
}
