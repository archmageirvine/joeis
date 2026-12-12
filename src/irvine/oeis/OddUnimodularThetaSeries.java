package irvine.oeis;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Extremal odd unimodular theta forms and their shadow expansions.
 * @author Gregory Morse
 */
public class OddUnimodularThetaSeries extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private final int mRank;
  private final int mShadowOrigin;
  private final Z[] mWeights;
  private final int mDenominatorPower;
  private Polynomial<Z> mSeries;
  private int mPrecision = -1;
  private int mN = -1;

  /**
   * Construct the theta series.
   * @param rank lattice dimension
   * @param minimum first possible positive norm; weights of order at least this must vanish
   */
  protected OddUnimodularThetaSeries(final int rank, final int minimum) {
    this(rank, minimum, -1);
  }

  /**
   * Construct a shadow series, indexed by successive norms separated by two.
   * @param rank lattice dimension
   * @param minimum first possible positive lattice norm; weights at or above this vanish
   * @param shadowOrigin shifted exponent parameter in rank/4-2*shadowOrigin
   */
  protected OddUnimodularThetaSeries(final int rank, final int minimum, final int shadowOrigin) {
    mRank = rank;
    mShadowOrigin = shadowOrigin;
    mWeights = new Z[minimum];
    mDenominatorPower = Math.max(12 * (minimum - 1) - rank, 0);
    final Polynomial<Z> theta = ThetaFunctions.theta3z(minimum);
    final Polynomial<Z> delta = ThetaFunctions.delta8(minimum).toPolynomial();
    Polynomial<Z> sum = RING.zero();
    for (int j = 0; j < minimum; ++j) {
      // Delta_8 has leading coefficient 1 at q. Enforce no norms below minimum.
      mWeights[j] = j == 0 ? Z.ONE : sum.coeff(j).negate();
      sum = RING.add(sum, RING.multiply(latticeBasis(theta, delta, j, minimum), mWeights[j]));
    }
  }

  private Polynomial<Z> latticeBasis(final Polynomial<Z> theta, final Polynomial<Z> delta, final int j, final int precision) {
    return RING.multiply(RING.pow(theta, mRank - 8 * j, precision), RING.pow(delta, j, precision), precision);
  }

  /**
   * The triangular number series psi(q).
   * @param precision maximum exponent
   * @return the truncated series
   */
  public static Polynomial<Z> psi(final int precision) {
    final long[] coeffs = new long[precision + 1];
    for (long j = 0, t = 0; t <= precision; t += ++j) {
      coeffs[(int) t] = 1;
    }
    return Polynomial.create(coeffs);
  }

  private void expand(final int precision) {
    final boolean shadow = mShadowOrigin >= 0;
    final Polynomial<Z> theta = shadow ? ThetaFunctions.theta4z(precision) : ThetaFunctions.theta3z(precision);
    final Polynomial<Z> other = shadow ? psi(precision) : ThetaFunctions.delta8(precision).toPolynomial();
    Polynomial<Z> sum = RING.zero();
    for (int j = 0; j < mWeights.length; ++j) {
      if (!mWeights[j].isZero()) {
        if (shadow) {
          // Conway and Sloane, A Note on Optimal Unimodular Lattices, Eq. (3).
          // Theta_2(q) = 2 q^(1/4) psi(q^2); use q^2 as the series variable.
          final int shift = mShadowOrigin - j;
          if (shift < 0) {
            throw new ArithmeticException("Shadow term before the chosen origin");
          }
          final Polynomial<Z> term = RING.multiply(RING.pow(theta, 8 * j, precision), RING.pow(other, mRank - 8 * j, precision), precision).shift(shift);
          final Z weight = mWeights[j].shiftLeft(mRank - 12 * j + mDenominatorPower);
          sum = RING.add(sum, RING.multiply(term, (j & 1) == 0 ? weight : weight.negate()));
        } else {
          sum = RING.add(sum, RING.multiply(latticeBasis(theta, other, j, precision), mWeights[j]));
        }
      }
    }
    mSeries = sum;
    mPrecision = precision;
  }

  @Override
  public Z next() {
    if (++mN > mPrecision) {
      expand(Math.max(8, 2 * mN));
    }
    final Z coefficient = mSeries.coeff(mN);
    if (mShadowOrigin < 0 || mDenominatorPower == 0) {
      return coefficient;
    }
    final Z[] qr = coefficient.divideAndRemainder(Z.ONE.shiftLeft(mDenominatorPower));
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral shadow coefficient");
    }
    return qr[0];
  }
}
