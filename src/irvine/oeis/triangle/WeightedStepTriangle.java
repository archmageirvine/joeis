package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Weighted counts of steps (1,0) and (d,e) from (0,0) to (n,k).
 * @author Gregory Morse
 */
public class WeightedStepTriangle extends BaseTriangle {
  private final Z mUnitWeight;
  private final Z mStepWeight;
  private final int mDown;
  private final int mAcross;

  /**
   * Construct the triangle.
   * @param unitWeight weight of the unit step
   * @param stepWeight weight of the longer step
   * @param down row increment of the longer step
   * @param across column increment of the longer step
   */
  protected WeightedStepTriangle(final int unitWeight, final int stepWeight, final int down, final int across) {
    super(0, 0, 0, n -> (int) ((long) n * across / down + 1));
    mUnitWeight = Z.valueOf(unitWeight);
    mStepWeight = Z.valueOf(stepWeight);
    mDown = down;
    mAcross = across;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k < 0 || k % mAcross != 0) {
      return Z.ZERO;
    }
    final int count = k / mAcross;
    if (n < 0 || count > n / mDown) {
      return Z.ZERO;
    }
    final int units = n - mDown * count;
    return Binomial.binomial(units + count, count).multiply(mUnitWeight.pow(units)).multiply(mStepWeight.pow(count));
  }
}
