package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Implicit unit series determined by bilateral sums of binomial powers.
 * @author Gregory Morse
 */
public abstract class BilateralCoefficientSequence extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final Map<Integer, List<Z>> mPowers = new HashMap<>();

  /**
   * Coefficient of A raised to an integer power, omitting the current unknown.
   * @param degree coefficient index
   * @param exponent power of A
   * @return coefficient
   */
  protected Z power(final int degree, final int exponent) {
    if (degree <= 0 || exponent == 0) {
      return degree == 0 ? Z.ONE : Z.ZERO;
    }
    if (exponent == 1) {
      return degree == mA.size() ? Z.ZERO : mA.get(degree);
    }
    final List<Z> row = mPowers.computeIfAbsent(exponent, k -> new ArrayList<>());
    if (row.isEmpty()) {
      row.add(Z.ONE);
    }
    // A P' = exponent A' P. Only cache coefficients already determined.
    while (row.size() <= degree) {
      final int d = row.size();
      Z sum = Z.ZERO;
      for (int i = 1; i <= d && i < mA.size(); ++i) {
        sum = sum.add(mA.get(i).multiply(row.get(d - i)).multiply((exponent + 1L) * i - d));
      }
      final Z value = sum.divide(d);
      if (d == mA.size()) {
        return value;
      }
      row.add(value);
    }
    return row.get(degree);
  }

  /**
   * Extract a coefficient of A^p (c + s x^k A^q)^r.
   * @param d degree
   * @param p outer exponent
   * @param c constant
   * @param s sign
   * @param k shift
   * @param q inner exponent
   * @param r binomial exponent
   * @return coefficient
   */
  protected Z term(final int d, final int p, final int c, final int s, final int k, final int q, final int r) {
    if (r == 0) {
      return power(d, p);
    }
    if (k < 0) {
      // Factor out the leading Laurent monomial before expanding.
      final long degree = d - (long) k * r;
      if (degree < 0) {
        return Z.ZERO;
      }
      final Z t = term(Math.toIntExact(degree), p + q * r, 1, s * c, -k, -q, r);
      return s < 0 && (r & 1) != 0 ? t.negate() : t;
    }
    if (d < 0) {
      return Z.ZERO;
    }
    if (k == 0 && q == 0) {
      return power(d, p).multiply(Z.valueOf(c + s).pow(r));
    }
    if (r < 0 && (k == 0 || c != 1)) {
      throw new IllegalArgumentException();
    }
    Z sum = Z.ZERO;
    Z bin = Z.ONE;
    for (int j = 0; d - k * j >= 0 && !bin.isZero(); ++j) {
      final Z coeff = power(d - k * j, p + q * j).multiply(bin);
      sum = sum.add(c == 1 ? coeff : coeff.multiply(Z.valueOf(c).pow(r - j)));
      bin = bin.multiply((long) s * (r - j)).divide(j + 1);
    }
    return sum;
  }

  /**
   * Solve for the next coefficient.
   * @param n positive degree
   * @return coefficient
   */
  protected abstract Z solve(int n);

  @Override
  public Z next() {
    final Z result = mA.isEmpty() ? Z.ONE : solve(mA.size());
    mA.add(result);
    return result;
  }
}
