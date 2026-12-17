package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Products in which the weight of the factor of degree k is a power
 * of the coefficient of degree k-1.
 * @author Gregory Morse
 */
public class SelfWeightedProduct extends CachedSequence {

  private final int mDistinct;
  private final int mRepeated;
  private final int mPower;
  private final List<Z> mLog = new ArrayList<>();

  /**
   * Construct the product.
   * @param offset index of the constant coefficient
   * @param distinct multiplicity of factors 1+w*x^k
   * @param repeated multiplicity of factors 1/(1-w*x^k)
   * @param power exponent of the preceding coefficient in w
   */
  public SelfWeightedProduct(final int offset, final int distinct, final int repeated, final int power) {
    super(offset);
    mDistinct = distinct;
    mRepeated = repeated;
    mPower = power;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.subtract(getOffset()).intValueExact();
    // Complete the logarithmic derivative in order on a direct lookup.
    while (mLog.size() < n) {
      a(getOffset() + mLog.size());
    }
    if (n == 0) {
      mLog.add(Z.ZERO);
      return Z.ONE;
    }
    // Coefficient of x^n in x F'(x)/F(x).
    Z log = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        final int r = n / k;
        final long mult = mRepeated + ((r & 1) == 1 ? mDistinct : -mDistinct);
        if (mult != 0) {
          log = log.add(a(getOffset() + k - 1).pow((long) mPower * r).multiply(k * mult));
        }
      }
    }
    mLog.add(log);
    Z sum = log;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mLog.get(k).multiply(a(getOffset() + n - k)));
    }
    return sum.divide(n);
  }
}
