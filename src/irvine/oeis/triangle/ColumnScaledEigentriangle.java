package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Scale column k of a triangle by the sum of row k-1 of the result.
 * The first column is unchanged.
 * @author Gregory Morse
 */
public class ColumnScaledEigentriangle extends AbstractSequence {

  private final Sequence mTriangle;
  private final List<Z> mScales = new ArrayList<>();
  private Z mSum = Z.ZERO;
  private int mK = 0;

  /**
   * Construct the eigentriangle.
   * @param offset sequence offset
   * @param triangle input triangle read by rows
   */
  protected ColumnScaledEigentriangle(final int offset, final Sequence triangle) {
    super(offset);
    mTriangle = triangle;
    mScales.add(Z.ONE);
  }

  @Override
  public Z next() {
    final Z t = mTriangle.next().multiply(mScales.get(mK++));
    mSum = mSum.add(t);
    if (mK == mScales.size()) {
      mScales.add(mSum);
      mSum = Z.ZERO;
      mK = 0;
    }
    return t;
  }
}
