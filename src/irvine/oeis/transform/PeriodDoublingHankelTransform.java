package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Hankel determinants of the period-doubling sequence and its complement.
 * @author Gregory Morse
 */
public class PeriodDoublingHankelTransform extends Sequence1 {
  private final boolean mComplement;
  private final List<Z> mDet = new ArrayList<>();
  private final List<Z> mLinear = new ArrayList<>();
  private final List<Z> mBorderSquared = new ArrayList<>();

  /**
   * Construct the transform.
   * @param complement use the complement of the period-doubling sequence
   */
  protected PeriodDoublingHankelTransform(final boolean complement) {
    mComplement = complement;
    mDet.add(Z.ONE);
    mLinear.add(Z.ZERO);
    mBorderSquared.add(Z.ONE);
  }

  @Override
  public Z next() {
    final int n = mDet.size();
    final int h = n / 2;
    final boolean positive = (h & 1) == 0;
    final Z det;
    final Z linear;
    if ((n & 1) == 0) {
      final Z d = mDet.get(h);
      final Z twice = mLinear.get(h).multiply2();
      final Z value = d.multiply(d.subtract(twice));
      final Z coefficient = d.multiply(twice);
      det = positive ? value : value.negate();
      linear = positive ? coefficient.negate() : coefficient;
    } else {
      final Z s = mBorderSquared.get(h);
      det = positive ? s : s.negate();
      linear = det;
    }
    mDet.add(det);
    mLinear.add(linear);
    mBorderSquared.add(mBorderSquared.get(h).multiply(mDet.get(n - h).square()));
    return mComplement ? ((n & 1) == 0 ? det.subtract(linear) : linear.subtract(det)) : det;
  }
}
