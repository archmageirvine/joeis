package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficient rows of an exponential of binomial-power polynomials.
 * @author Gregory Morse
 */
public class BinomialPowerCycleTriangle extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mPower;
  private final int mWidth;
  private final boolean mDiagonal;
  private final List<Polynomial<Z>> mWeights = new ArrayList<>();
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param power exponent on the binomial coefficients
   * @param width multiplier of the row index in the binomial coefficients
   * @param diagonal return only the main diagonal
   */
  protected BinomialPowerCycleTriangle(final int power, final int width, final boolean diagonal) {
    mPower = power;
    mWidth = width;
    mDiagonal = diagonal;
    mWeights.add(RING.one());
    mRows.add(RING.one());
  }

  private void advance() {
    final int n = mRows.size();
    final int degree = mWidth * n;
    final Polynomial<Z> w = RING.empty();
    for (int k = 0; k <= degree; ++k) {
      w.add(Binomial.binomial(degree, k).pow(mPower));
    }
    mWeights.add(w);
    Polynomial<Z> row = RING.zero();
    for (int j = 1; j <= n; ++j) {
      row = RING.add(row, RING.multiply(mWeights.get(j), mRows.get(n - j), degree));
    }
    final Polynomial<Z> normalized = RING.empty();
    for (int k = 0; k <= degree; ++k) {
      normalized.add(row.coeff(k).divide(n));
    }
    mRows.add(normalized);
  }

  @Override
  public Z next() {
    if (mN == mRows.size()) {
      advance();
    }
    final Z term = mRows.get(mN).coeff(mDiagonal ? mN : mK);
    if (mDiagonal || ++mK > mWidth * mN) {
      ++mN;
      mK = 0;
    }
    return term;
  }
}
