package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * Coefficients of the sum of x^(k*(k+r)) / Product_{j=1..k}(1-x^j).
 * @author Gregory Morse
 */
public class RogersRamanujanSeries extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private final int mParameter;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param parameter the integer r
   */
  protected RogersRamanujanSeries(final int parameter) {
    mParameter = parameter;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z result = Z.ZERO;
    for (int k = 1; (long) k * (k + mParameter) <= mN; ++k) {
      // Conjugate partitions with parts <= k and pad them with ones.
      result = result.add(mPartitions.a(mN - k * (k + mParameter) + k, k));
    }
    return result;
  }
}
