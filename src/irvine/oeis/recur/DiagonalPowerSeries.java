package irvine.oeis.recur;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Series determined by diagonal coefficients of integral powers.
 * @author Gregory Morse
 */
public class DiagonalPowerSeries extends Sequence0 {

  private final int mParts;
  private final int mExponent;
  private final ArrayList<Z> mA = new ArrayList<>();

  /**
   * Construct the series with diagonal target (parts*n)!/(n!)^parts.
   * @param parts number of equal parts
   * @param exponent multiplier of n in the power
   */
  protected DiagonalPowerSeries(final int parts, final int exponent) {
    mParts = parts;
    mExponent = exponent;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    final long p = (long) mExponent * n;
    final Z[] b = new Z[n + 1];
    b[0] = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      Z s = Z.ZERO;
      // Differentiate B=A^p and use A*B'=p*A'*B, with a(n) set to zero.
      for (int i = 1; i <= j && i < n; ++i) {
        s = s.add(mA.get(i).multiply(b[j - i]).multiply((p + 1) * i - j));
      }
      b[j] = s.divide(j);
    }
    final Z target = Functions.FACTORIAL.z((long) mParts * n).divide(Functions.FACTORIAL.z(n).pow(mParts));
    final Z a = target.subtract(b[n]).divide(p);
    mA.add(a);
    return a;
  }
}
