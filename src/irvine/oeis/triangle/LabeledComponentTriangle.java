package irvine.oeis.triangle;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.BellMatrixTransformSequence;

/**
 * Labeled structures by order and number of connected components.
 * @author Gregory Morse
 */
public class LabeledComponentTriangle extends AbstractSequence {

  private final ArrayList<Z> mCounts = new ArrayList<>();
  private final BellMatrixTransformSequence mBell = new BellMatrixTransformSequence(mCounts);
  private final Sequence mConnected;
  private final int mMinSize;
  private int mN;
  private int mK;

  /**
   * Construct a triangle with component counts starting at the minimum size.
   * @param offset first row (zero includes column zero)
   * @param minSize smallest allowed component
   * @param connected counts of connected structures
   */
  protected LabeledComponentTriangle(final int offset, final int minSize, final Sequence connected) {
    super(offset);
    mMinSize = minSize;
    mConnected = connected;
    mN = offset - 1;
    mK = offset;
  }

  /**
   * Extract connected counts beginning at order one by taking the EGF logarithm.
   * @param all total counts starting with 1 at order zero
   * @return connected counts
   */
  public static Sequence connected(final Sequence all) {
    return new Sequence1() {
      private final ArrayList<Z> mTotals = new ArrayList<>();
      private final ArrayList<Z> mConnectedCounts = new ArrayList<>();

      @Override
      public Z next() {
        final int n = mTotals.size();
        if (n == 0) {
          all.next(); // Empty structure
        }
        final Z total = all.next();
        Z count = total;
        // Subtract structures with a proper component containing label 1.
        for (int j = 0; j < n; ++j) {
          count = count.subtract(Binomial.binomial(n, j).multiply(mConnectedCounts.get(j)).multiply(mTotals.get(n - j - 1)));
        }
        mTotals.add(total);
        mConnectedCounts.add(count);
        return count;
      }
    };
  }

  @Override
  public Z next() {
    if (++mK > mN / mMinSize) {
      ++mN;
      mK = getOffset() == 0 ? 0 : 1;
      while (mCounts.size() < mN) {
        mCounts.add(mCounts.size() + 1 < mMinSize ? Z.ZERO : mConnected.next());
      }
    }
    return mBell.get(mN, mK);
  }
}
