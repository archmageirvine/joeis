package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of A with constant 1 such that the degree n coefficients of
 * A^(n+1) and (1 + x A^(a*n+b))^(n+1) agree.
 * @author Gregory Morse
 */
public class ImplicitBinomialPowers extends Sequence0 {

  private final int mSlope;
  private final int mIntercept;
  private final List<Z> mA = new ArrayList<>();

  /**
   * Construct the series.
   * @param slope coefficient of n in the inner exponent
   * @param intercept constant in the inner exponent
   */
  protected ImplicitBinomialPowers(final int slope, final int intercept) {
    mSlope = slope;
    mIntercept = intercept;
  }

  // For G = F^p with F(0) = 1, use F G' = p F' G.
  private Z[] power(final Z[] f, final long p) {
    final Z[] g = new Z[f.length];
    g[0] = Z.ONE;
    for (int k = 1; k < f.length; ++k) {
      Z sum = Z.ZERO;
      for (int i = 1; i <= k; ++i) {
        sum = sum.add(f[i].multiply(g[k - i]).multiply((p + 1) * i - k));
      }
      g[k] = sum.divide(k);
    }
    return g;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // The shift makes the right side independent of the unknown coefficient.
    final Z[] inner = power(mA.toArray(new Z[0]), (long) mSlope * n + mIntercept);
    final Z[] f = new Z[n + 1];
    f[0] = Z.ONE;
    System.arraycopy(inner, 0, f, 1, n);
    final Z right = power(f, n + 1)[n];
    mA.add(Z.ZERO);
    final Z left = power(mA.toArray(new Z[0]), n + 1)[n];
    final Z[] qr = right.subtract(left).divideAndRemainder(Z.valueOf(n + 1));
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    mA.set(n, qr[0]);
    return qr[0];
  }
}
