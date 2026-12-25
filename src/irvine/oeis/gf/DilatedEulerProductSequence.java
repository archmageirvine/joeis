package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * The product of Euler functions at the successive powers of a fixed dilation.
 * @author Gregory Morse
 */
public class DilatedEulerProductSequence extends AbstractSequence {

  private final int mDilation;
  private final List<Z> mCoefficients = new ArrayList<>();

  /**
   * Construct the series.
   * @param offset first sequence index
   * @param dilation dilation factor, at least two
   */
  protected DilatedEulerProductSequence(final int offset, final int dilation) {
    super(offset);
    mDilation = dilation;
  }

  private Z coefficient(final long n) {
    return n >= 0 && n % mDilation == 0 ? mCoefficients.get((int) (n / mDilation)) : Z.ZERO;
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    if (n == 0) {
      mCoefficients.add(Z.ONE);
      return Z.ONE;
    }
    // A(x) = E(x) A(x^d); E(x) is Euler's pentagonal series.
    Z total = coefficient(n);
    for (long j = 1, k; (k = j * (3 * j - 1) / 2) <= n; ++j) {
      final Z value = coefficient(n - k).add(coefficient(n - k - j));
      total = (j & 1) == 0 ? total.add(value) : total.subtract(value);
    }
    mCoefficients.add(total);
    return total;
  }
}
