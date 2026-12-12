package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;

/**
 * Sums of previously filled neighbors on a hexagonal spiral.
 * @author Gregory Morse
 */
public class HexagonalSpiralSum extends AbstractSequence {

  private final ArrayList<Z> mValues = new ArrayList<>();
  private final boolean mPrevious;
  private final boolean mTwoLargest;
  private int mN = -1;

  /**
   * Construct a hexagonal neighbor sum.
   * @param offset sequence offset
   * @param previous use the previous cell and include its value
   * @param twoLargest include only the two largest neighbor values
   * @param initial initial terms
   */
  protected HexagonalSpiralSum(final int offset, final boolean previous, final boolean twoLargest, final Z... initial) {
    super(offset);
    mValues.addAll(Arrays.asList(initial));
    mPrevious = previous;
    mTwoLargest = twoLargest;
  }

  @Override
  public Z next() {
    if (++mN < mValues.size()) {
      return mValues.get(mN);
    }
    Z sum = mPrevious ? mValues.get(mN - 1) : Z.ZERO;
    Z largest = Z.ZERO;
    Z second = Z.ZERO;
    for (final long k : EisensteinSpiralGeometry.neighbors(mPrevious ? mN - 1 : mN)) {
      if (k < mN) {
        final Z v = mValues.get((int) k);
        if (!mTwoLargest) {
          sum = sum.add(v);
        } else if (v.compareTo(largest) >= 0) {
          second = largest;
          largest = v;
        } else if (v.compareTo(second) > 0) {
          second = v;
        }
      }
    }
    if (mTwoLargest) {
      sum = sum.add(largest).add(second);
    }
    mValues.add(sum);
    return sum;
  }
}
