package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of A(x) = x + ... satisfying A(c A(x)^k + d A(x)^(k+1)) = c x^k + t x^(k+1).
 * @author Gregory Morse
 */
public class BinomialComposition extends Sequence1 {

  private final int mK;
  private final int mC;
  private final int mD;
  private final int mT;
  private final List<Z[]> mF = new ArrayList<>();
  private final List<Z[]> mB = new ArrayList<>();

  /**
   * Construct the series.
   * @param k leading exponent, at least two
   * @param c leading coefficient
   * @param d second coefficient inside A
   * @param t second coefficient on the right
   */
  protected BinomialComposition(final int k, final int c, final int d, final int t) {
    mK = k;
    mC = c;
    mD = d;
    mT = t;
    for (int j = 0; j < k; ++j) {
      mB.add(new Z[1]);
    }
  }

  private static Z convolution(final List<Z[]> powers, final int n, final int j, final int order) {
    Z sum = Z.ZERO;
    for (int i = Math.max(1, order); i <= n - order * (j - 1); ++i) {
      sum = sum.add(powers.get(i)[1].multiply(powers.get(n - i)[j - 1]));
    }
    return sum;
  }

  @Override
  public Z next() {
    // Store powers of F = A/x and B = c A^k + d A^(k+1) by degree.
    final int n = mF.size();
    final int degree = n + mK;
    final Z[] f = new Z[mK + 2];
    final Z[] b = new Z[degree / mK + 1];
    mF.add(f);
    if (n == 0) {
      java.util.Arrays.fill(f, Z.ONE);
      b[1] = Z.valueOf(mC);
    } else {
      // First omit [x^n] F. It occurs only in the leading power, with multiplier c*k.
      f[1] = Z.ZERO;
      for (int j = 2; j <= mK + 1; ++j) {
        f[j] = f[j - 1].add(convolution(mF, n, j, 0));
      }
      b[1] = Z.valueOf(n == 1 ? mT : 0);
      for (int j = 2; j < b.length; ++j) {
        b[j] = convolution(mB, degree, j, mK);
        b[1] = b[1].subtract(mF.get(j - 1)[1].multiply(b[j]));
      }
      final Z value = b[1].subtract(f[mK].multiply(mC)).subtract(mF.get(n - 1)[mK + 1].multiply(mD));
      final Z[] qr = value.divideAndRemainder(Z.valueOf((long) mC * mK));
      if (!qr[1].isZero()) {
        throw new ArithmeticException();
      }
      for (int j = 1; j < f.length; ++j) {
        f[j] = f[j].add(qr[0].multiply(j));
      }
    }
    mB.add(b);
    return f[1];
  }
}
