package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Flatten a transformation of each composition in standard order.
 * @author Gregory Morse
 */
public class CompositionPartArray extends AbstractSequence {
  private final Function<int[], int[]> mMap;
  private Z mRank = Z.NEG_ONE;
  private int[] mRow = new int[0];
  private int mPosition = 0;

  /**
   * Choose the row transformation.
   * @param offset first flattened index
   * @param map function producing a row from the composition parts
   */
  protected CompositionPartArray(final int offset, final Function<int[], int[]> map) {
    super(offset);
    mMap = map;
  }

  @Override
  public Z next() {
    while (mPosition == mRow.length) {
      mRank = mRank.add(1);
      mRow = mMap.apply(CompositionRankFilter.composition(mRank));
      mPosition = 0;
    }
    return Z.valueOf(mRow[mPosition++]);
  }
}
