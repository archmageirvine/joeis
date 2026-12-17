package irvine.oeis.gf;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of products of <code>1+a*x^(2^k-1)+b*x^(2^k)</code>.
 * @author Gregory Morse
 */
public class DyadicTrinomialProduct extends Sequence0 {

  private final int mStart;
  private final Z mA;
  private final Z mB;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param start least k in the product
   * @param a coefficient of the lower power
   * @param b coefficient of the higher power
   */
  public DyadicTrinomialProduct(final int start, final int a, final int b) {
    mStart = start;
    mA = Z.valueOf(a);
    mB = Z.valueOf(b);
  }

  @Override
  public Z next() {
    ++mN;
    // With j lower powers selected, the chosen factors are the set bits of n+j.
    Z sum = Z.ZERO;
    for (int j = 0; j <= Long.SIZE - Long.numberOfLeadingZeros(mN + 1); ++j) {
      final long bits = mN + j;
      if (Long.numberOfTrailingZeros(bits) >= mStart) {
        final int r = Long.bitCount(bits);
        if (j <= r) {
          sum = sum.add(Binomial.binomial(r, j).multiply(mA.pow(j)).multiply(mB.pow(r - j)));
        }
      }
    }
    return sum;
  }
}
