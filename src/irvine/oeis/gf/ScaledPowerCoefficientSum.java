package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients constrained by partial sums of powers of a rescaled generating function.
 * @author Gregory Morse
 */
public class ScaledPowerCoefficientSum extends Sequence0 {

  private final int mBase;
  private final int mExponent;
  private final List<Z> mA = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param base constant target base, or zero to use the power index
   * @param exponent fixed target exponent, or zero to use the index minus one
   */
  protected ScaledPowerCoefficientSum(final int base, final int exponent) {
    mBase = base;
    mExponent = exponent;
  }

  @Override
  public Z next() {
    final int m = mA.size();
    if (m == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    final int n = m + 1;
    final Z[] power = new Z[n];
    power[0] = Z.ONE;
    Z sum = Z.ONE;
    // For B = A^n, A B' = n A' B. Treat the next unknown coefficient of A as zero.
    for (int j = 1; j <= m; ++j) {
      Z v = Z.ZERO;
      for (int k = 1; k <= Math.min(j, m - 1); ++k) {
        v = v.add(mA.get(k).multiply(power[j - k]).multiply((n + 1L) * k - j));
      }
      power[j] = v.divide(j);
      sum = sum.multiply(n).add(power[j]);
    }
    final Z target = Z.valueOf(mBase == 0 ? n : mBase).pow(mExponent == 0 ? m : mExponent);
    final Z term = target.multiply(Z.valueOf(n).pow(m)).subtract(sum).divide(n);
    mA.add(term);
    return term;
  }
}
