package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of <code>1 + x H(1)</code>, where
 * <code>H(k) = (1 + c(k) x H(k+1))^e(k)</code>.
 * @author Gregory Morse
 */
public class NestedPowerSeries extends AbstractSequence {

  private final IntFunction<Z> mExponent;
  private final IntUnaryOperator mScale;
  private final List<List<Z>> mRows = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param exponent exponent at each depth, starting at 1
   * @param scale multiplier at each depth, starting at 1
   */
  public NestedPowerSeries(final int offset, final IntFunction<Z> exponent, final IntUnaryOperator scale) {
    super(offset);
    mExponent = exponent;
    mScale = scale;
  }

  /**
   * Construct the sequence with unit multipliers.
   * @param offset first index
   * @param exponent exponent at each depth, starting at 1
   */
  public NestedPowerSeries(final int offset, final IntFunction<Z> exponent) {
    this(offset, exponent, k -> 1);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final List<Z> row = new ArrayList<>();
    row.add(Z.ONE);
    mRows.add(row);
    // Extend one diagonal using (1 + cxB)A' = ec(xB)'A for A = H(k), B = H(k+1).
    for (int k = mN - 1; k >= 1; --k) {
      final int n = mN - k;
      final List<Z> a = mRows.get(k - 1);
      final List<Z> b = mRows.get(k);
      final Z ep = mExponent.apply(k).add(1);
      Z sum = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        sum = sum.add(a.get(n - j).multiply(b.get(j - 1)).multiply(ep.multiply(j).subtract(n)));
      }
      a.add(sum.multiply(mScale.applyAsInt(k)).divide(n));
    }
    return mRows.get(0).get(mN - 1);
  }
}
