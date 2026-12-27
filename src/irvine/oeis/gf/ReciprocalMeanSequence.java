package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Iterate the mean of F(x) and 1/F(-x F(x)^k), starting at 1+2x.
 * @author Gregory Morse
 */
public class ReciprocalMeanSequence extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mPower;
  private final boolean mAgm;
  private int mN = -1;
  private int mLimit = 1;
  private Polynomial<Z> mG = Polynomial.create(1, 2);
  private Polynomial<Z> mTerms = mG;
  private int mKnown = 1;
  private int mCompleted = 1;

  /**
   * Construct the sequence.
   * @param power exponent k
   * @param agm use the arithmetic-geometric mean instead of the arithmetic mean
   */
  public ReciprocalMeanSequence(final int power, final boolean agm) {
    mPower = power;
    mAgm = agm;
  }

  // Group terms into blocks to avoid a full series multiplication per coefficient.
  private Polynomial<Z> compose(final Polynomial<Z> f, final Polynomial<Z> x) {
    final int step = (int) Math.sqrt(mLimit);
    final List<Polynomial<Z>> powers = new ArrayList<>();
    powers.add(RING.one());
    for (int i = 1; i <= step; ++i) {
      powers.add(RING.multiply(powers.get(i - 1), x, mLimit));
    }
    Polynomial<Z> sum = RING.zero();
    for (int k = f.degree() / step * step; k >= 0; k -= step) {
      sum = RING.multiply(sum, powers.get(step), mLimit - k);
      for (int j = 0; j < step && k + j <= f.degree(); ++j) {
        sum = RING.add(sum, RING.multiply(powers.get(j).truncate(mLimit - k), f.coeff(k + j)));
      }
    }
    return sum;
  }

  private Z half(final Z v) {
    if (!v.isEven()) {
      throw new ArithmeticException("Nonintegral mean");
    }
    return v.divide2();
  }

  private Polynomial<Z> mean(Polynomial<Z> a, Polynomial<Z> b) {
    while (!a.equals(b)) {
      final Z[] sum = new Z[mLimit + 1];
      for (int i = 0; i <= mLimit; ++i) {
        sum[i] = half(a.coeff(i).add(b.coeff(i)));
      }
      if (!mAgm) {
        return Polynomial.create(sum);
      }
      final Polynomial<Z> product = RING.multiply(a, b, mLimit);
      final Z[] root = new Z[mLimit + 1];
      root[0] = Z.ONE;
      for (int i = 1; i <= mLimit; ++i) {
        Z t = product.coeff(i);
        for (int j = 1; j < i; ++j) {
          t = t.subtract(root[j].multiply(root[i - j]));
        }
        root[i] = half(t);
      }
      a = Polynomial.create(sum);
      b = Polynomial.create(root);
    }
    return a;
  }

  // Once the first d coefficients agree with their reciprocal transform, they
  // are unchanged by every later iteration. Extend the next block gradually.
  private void advance() {
    final Polynomial<Z> x = RING.negate(RING.pow(mG, mPower, mLimit - 1)).shift(1);
    final Polynomial<Z> b = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.inverse(compose(mG, x)), mLimit);
    while (mKnown < mLimit && mG.coeff(mKnown + 1).equals(b.coeff(mKnown + 1))) {
      ++mKnown;
    }
    if (mKnown < mLimit) {
      mG = mean(mG, b);
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (mKnown == mLimit && mN >= mLimit - mLimit / 5) {
      mTerms = mG;
      mCompleted = mLimit;
      mG = Polynomial.create(1, 2);
      mKnown = 1;
      mLimit += 1 + mLimit / 3;
    }
    for (int i = 0; mKnown < mLimit && (i < 3 || (mN > mCompleted && mKnown < mN)); ++i) {
      advance();
    }
    return (mN <= mCompleted ? mTerms : mG).coeff(mN);
  }
}
