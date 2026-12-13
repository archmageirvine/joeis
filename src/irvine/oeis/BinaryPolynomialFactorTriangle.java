package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001037;

/**
 * Monic polynomials over GF(2) by degree and number of irreducible factors.
 * @author Gregory Morse
 */
public class BinaryPolynomialFactorTriangle extends Sequence1 {
  private final boolean mDistinct;
  private final A001037 mIrreducibles = new A001037();
  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z[]> mLog = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();
  private int mN = 0;
  private int mK = 1;

  /**
   * Select the factor statistic.
   * @param distinct count distinct factors rather than multiplicities
   */
  protected BinaryPolynomialFactorTriangle(final boolean distinct) {
    mDistinct = distinct;
    mCounts.add(Z.ZERO);
    mRows.add(new Z[] {Z.ONE});
    mLog.add(new Z[] {Z.ZERO});
    mIrreducibles.next();
  }

  private int maxDistinct(final int weight) {
    int total = 0;
    int remaining = weight;
    for (int d = 1; d <= remaining; ++d) {
      final int use = mCounts.get(d).min(Z.valueOf(remaining / d)).intValueExact();
      total += use;
      remaining -= d * use;
    }
    return total;
  }

  private Z[] logarithmicDerivative(final int n) {
    final Z[] term = new Z[n + 1];
    Arrays.fill(term, Z.ZERO);
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        final int exponent = n / d;
        final Z weight = mCounts.get(d).multiply(d);
        if (mDistinct) {
          // One irreducible contributes (1-(1-y)*t)/(1-t), t=x^d.
          for (int k = 1; k <= exponent; ++k) {
            term[k] = term[k].signedAdd((k & 1) != 0, weight.multiply(Functions.BINOMIAL.z(exponent, k)));
          }
        } else {
          // One irreducible contributes 1/(1-y*t).
          term[exponent] = term[exponent].add(weight);
        }
      }
    }
    return term;
  }

  private void appendRow() {
    final int n = ++mN;
    mCounts.add(mIrreducibles.next());
    mLog.add(logarithmicDerivative(n));
    final Z[] row = new Z[1 + (mDistinct ? maxDistinct(n) : n)];
    Arrays.fill(row, Z.ZERO);
    // If F is the marked product, use n*[x^n]F = [x^n]F*(x*F'/F).
    for (int degree = 1; degree <= n; ++degree) {
      final Z[] logarithm = mLog.get(degree);
      final Z[] smaller = mRows.get(n - degree);
      for (int k = 1; k < Math.min(row.length, logarithm.length); ++k) {
        if (!logarithm[k].isZero()) {
          for (int j = 0; j < Math.min(row.length - k, smaller.length); ++j) {
            if (!smaller[j].isZero()) {
              row[j + k] = row[j + k].add(logarithm[k].multiply(smaller[j]));
            }
          }
        }
      }
    }
    for (int k = 1; k < row.length; ++k) {
      row[k] = row[k].divide(n);
    }
    mRows.add(row);
    mK = 1;
  }

  @Override
  public Z next() {
    if (mK >= mRows.get(mN).length) {
      appendRow();
    }
    return mRows.get(mN)[mK++];
  }
}
