package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Diagonal sums (or their logarithmic exponential) of powers of binomial-power polynomials.
 * @author Gregory Morse
 */
public class DiagonalBinomialPowerSum extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mPower;
  private final int mOuter;
  private final boolean mExponential;
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private final List<Q> mLogCoefficients = new ArrayList<>();
  private final List<Z> mCoefficients = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param power exponent on the binomial coefficients
   * @param outer outer series exponent, or zero to use the row index
   * @param exponential use the logarithmic exponential
   */
  protected DiagonalBinomialPowerSum(final int power, final int outer, final boolean exponential) {
    mPower = power;
    mOuter = outer;
    mExponential = exponential;
  }

  private Z coefficient(final int j, final int k) {
    final Polynomial<Z> p = mRows.get(j);
    final int exp = mOuter == 0 ? j : mOuter;
    if (k > (long) exp * j) {
      return Z.ZERO;
    }
    if (exp == 2) {
      Z value = Z.ZERO;
      for (int i = Math.max(0, k - j); i < (k + 1) / 2; ++i) {
        value = value.add(p.coeff(i).multiply(p.coeff(k - i)));
      }
      return value.multiply2().add((k & 1) == 0 ? p.coeff(k / 2).square() : Z.ZERO);
    }
    return RING.pow(p, exp, k).coeff(k);
  }

  @Override
  public Z next() {
    ++mN;
    final Polynomial<Z> row = RING.empty();
    Z c = Z.ONE;
    for (int j = 0; j <= mN; ++j) {
      row.add(c.pow(mPower));
      c = c.multiply(mN - j).divide(j + 1);
    }
    mRows.add(row);
    if (!mExponential) {
      Z sum = Z.ZERO;
      for (int j = 0; j <= mN; ++j) {
        sum = sum.add(coefficient(j, mN - j));
      }
      return sum;
    }
    Q log = Q.ZERO;
    for (int j = 1; j <= mN; ++j) {
      log = log.add(new Q(coefficient(j, mN - j), Z.valueOf(j)));
    }
    mLogCoefficients.add(log.multiply(mN));
    Q sum = Q.ZERO;
    for (int j = 1; j <= mN; ++j) {
      sum = sum.add(mLogCoefficients.get(j).multiply(mCoefficients.get(mN - j)));
    }
    final Z term = mN == 0 ? Z.ONE : sum.divide(mN).toZ();
    mCoefficients.add(term);
    return term;
  }
}
