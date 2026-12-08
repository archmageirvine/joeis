package irvine.oeis.a145;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Coefficients of x/((1-x-x^4)(1-x)^(k-1)) as polynomials in k.
 * @author Gregory Morse
 */
class BinomialPolynomialRows {

  private final List<Z> mParts = new ArrayList<>(List.of(Z.ONE));
  private final List<Z[]> mBasis = new ArrayList<>();
  private Z[] mCoefficients = {Z.ONE};

  BinomialPolynomialRows() {
    mBasis.add(new Z[] {Z.ONE});
  }

  private void ensureParts(final int n) {
    for (int j = mParts.size(); j <= n; ++j) {
      mParts.add(j >= 4 ? mParts.get(j - 1).add(mParts.get(j - 4)) : mParts.get(j - 1));
    }
  }

  private void ensureBasis(final int n) {
    for (int r = mBasis.size(); r <= n; ++r) {
      final Z[] previous = mBasis.get(r - 1);
      final Z[] row = new Z[r + 1];
      row[0] = previous[0].multiply(r - 2L);
      for (int j = 1; j < r; ++j) {
        row[j] = previous[j - 1].add(previous[j].multiply(r - 2L));
      }
      row[r] = Z.ONE;
      mBasis.add(row);
    }
  }

  Z scaledCoefficient(final int n, final int k) {
    if (mCoefficients.length != n + 1) {
      ensureParts(n);
      ensureBasis(n);
      mCoefficients = new Z[n + 1];
      Arrays.fill(mCoefficients, Z.ZERO);
      Z ratio = Z.ONE;
      // [x^r](1-x)^(1-k) = (k-1)k...(k+r-2)/r!.
      // The incoming row index n is the desired coefficient of x before
      // multiplication by x; thus it is the polynomial degree.
      for (int r = n; r >= 0; --r) {
        final Z weight = ratio.multiply(mParts.get(n - r));
        final Z[] basis = mBasis.get(r);
        for (int j = 0; j <= r; ++j) {
          mCoefficients[j] = mCoefficients[j].add(weight.multiply(basis[j]));
        }
        ratio = ratio.multiply(r);
      }
    }
    return mCoefficients[k];
  }

  Z numerator(final int n, final int k) {
    final Z c = scaledCoefficient(n, k);
    return c.divide(c.gcd(Functions.FACTORIAL.z(n)));
  }

  Z denominator(final int n, final int k) {
    final Z denom = Functions.FACTORIAL.z(n);
    return denom.divide(denom.gcd(scaledCoefficient(n, k)));
  }

  Z coefficient(final int n, final int k) {
    if (n == 0) {
      return Z.ZERO;
    }
    ensureParts(n - 1);
    if (k == 0) {
      return n == 1 ? Z.ONE : mParts.get(n - 1).subtract(mParts.get(n - 2));
    }
    Z result = mParts.get(n - 1);
    for (int r = 1; r < n; ++r) {
      result = result.add(Binomial.binomial(k + r - 2L, r).multiply(mParts.get(n - 1 - r)));
    }
    return result;
  }

  static Z recurrence(final int k, final int m) {
    if (k < 0) {
      return Z.ZERO;
    }
    final int r = Math.max(0, k - 1);
    final Z c = Binomial.binomial(r, m - 4).subtract(Binomial.binomial(r, m)).subtract(Binomial.binomial(r, m - 1));
    return (m & 1) == 0 ? c : c.negate();
  }
}
