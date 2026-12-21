package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Implicit bilateral sums of x^(d*j+d-1) (1-x^(j-d+2))^(j+1) A^j for d = 2, 3.
 * For d = 1 the summands are x^j (1-x^j)^(j+2k) A^j.
 * @author Gregory Morse
 */
public class BilateralLaurentSeries extends Sequence0 {

  private final int mStep;
  private final int mK;
  private final int mPower;
  private final int mFactor;
  private final HashMap<Integer, List<Z>> mPowers = new HashMap<>();
  private final List<Z> mA = new ArrayList<>();

  /**
   * Construct the series. The multiplying factor is negative for alternating sums.
   * @param step coefficient of the summation index in the exponent of x
   * @param k first pole of maximal order, at index -k
   * @param power exponent of A on the left
   * @param factor normalized left hand side multiplier, signed to select the binomial
   */
  protected BilateralLaurentSeries(final int step, final int k, final int power, final int factor) {
    mStep = step;
    mK = k;
    mPower = power;
    mFactor = factor;
  }

  private Z power(final int p, final int n) {
    if (p == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (p == 1) {
      return mA.get(n);
    }
    final List<Z> coeffs = mPowers.computeIfAbsent(p, key -> new ArrayList<>());
    while (coeffs.size() <= n) {
      final int d = coeffs.size();
      // A(0) = 1, so division by A also uses only previous coefficients.
      Z c = p < 0 ? power(p + 1, d) : Z.ZERO;
      for (int i = p < 0 ? 1 : 0; i <= d; ++i) {
        if (p < 0) {
          c = c.subtract(mA.get(i).multiply(coeffs.get(d - i)));
        } else {
          c = c.add(mA.get(i).multiply(power(p - 1, d - i)));
        }
      }
      coeffs.add(c);
    }
    return coeffs.get(n);
  }

  // Coefficient in A^p (1 +/- x^s)^b, including negative b.
  private Z term(final int p, final int b, final int s, final int n) {
    Z sum = Z.ZERO;
    Z bin = Z.ONE;
    for (int i = 0, j = n; j >= 0 && !bin.isZero(); ++i, j -= s) {
      sum = sum.add(bin.multiply(power(p, j)));
      bin = bin.multiply(mFactor < 0 ? b - i : i - b).divide(i + 1);
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    mA.add(Z.ZERO);
    // Clear the pole by multiplying by A^(k+1) and x^(k(k+1)) for step 1, x otherwise.
    // For index -h the resulting valuation is (h-k)(h-k-1).
    // Only h=k contributes the unknown coefficient, with multiplier 1.
    final int shift = mStep == 1 ? mK * (mK + 1) : 1;
    final int exp = mStep == 1 ? 2 * mK : 1;
    final int delta = Math.max(0, mStep - 2);
    Z sum = power(mK + 1 + mPower, n - 1).multiply(Math.abs(mFactor));
    for (int h = 1; h <= mK + 1 || (h - mK) * (h - mK - 1) <= n; ++h) {
      final int d = h - mK;
      final int degree = n - d * (d - 1);
      if (degree >= 0) {
        final Z t = term(1 - d, exp - h, h + delta, degree);
        sum = (d & 1) == 0 ? sum.subtract(t) : sum.add(t);
      }
    }
    // At index zero the binomial vanishes except in these two cases.
    if (mStep == 3 && n >= 2) {
      sum = sum.add(power(2, n - 2));
      if (n >= 3) {
        sum = sum.subtract(power(2, n - 3));
      }
    } else if (mFactor < 0 && n >= 2) {
      sum = sum.add(power(2, n - 2).multiply2());
    }
    for (int i = delta + 1, j = n - shift - (mStep - 1) - mStep * i; j >= 0; ++i, j -= mStep) {
      final Z t = term(mK + 1 + i, exp + i, i - delta, j);
      sum = ((mFactor < 0 ? i + 1 : mStep == 1 ? mK : 0) & 1) == 0 ? sum.subtract(t) : sum.add(t);
    }
    mA.set(n, sum);
    return sum;
  }
}
