package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.MatrixField;
import irvine.math.group.PolynomialRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Scaled mass-weighted theta series of odd unimodular lattices.
 * @author Gregory Morse
 */
public class AverageUnimodularThetaSeries extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private final int mDimension;
  private final Q[] mWeights;
  private List<Polynomial<Z>> mBasis;
  private int mPrecision;
  private int mN = -1;

  /**
   * Construct the series.
   * @param dimension rank of the lattices
   * @param scale integer multiplier of the normalized genus average
   */
  public AverageUnimodularThetaSeries(final int dimension, final long scale) {
    mDimension = dimension;
    final int r = dimension / 4;
    mWeights = new Q[r + 1];
    expand(4 * r, scale);
  }

  private void expand(final int precision, final long scale) {
    final Polynomial<Z> t2 = ThetaFunctions.theta2z4(precision);
    final Polynomial<Z> t3 = ThetaFunctions.theta3z(precision);
    final Polynomial<Z> t4 = RING.pow(ThetaFunctions.theta4z(precision), 4, precision);
    final int r = mWeights.length - 1;
    final boolean initializing = mBasis == null;
    final DefaultMatrix<Q> constraints = initializing ? new DefaultMatrix<>(r + 1, r + 1, Q.ZERO) : null;
    final Z factor = Z.ONE.shiftLeft(mDimension - 2);
    mBasis = new ArrayList<>();
    for (int j = 0; j <= r; ++j) {
      final Polynomial<Z> theta = RING.pow(t3, mDimension - 4 * j, precision);
      final Polynomial<Z> a = RING.multiply(theta, RING.pow(t2, j, precision), precision);
      final Polynomial<Z> b = RING.multiply(theta, RING.pow(t4, j, precision), precision);
      final Polynomial<Z> f = RING.add(a, b);
      mBasis.add(f);
      if (initializing) {
        // Conway and Sloane, A Note on Optimal Unimodular Lattices, Eq. (5).
        // Normalize the sum; the auxiliary series obeys alpha(4i) = 2^(d-2) alpha(i).
        constraints.set(0, j, new Q(f.coeff(0)));
        for (int k = 1; k <= r; ++k) {
          final int i = k == r && (mDimension & 7) == 4 ? r : k - 1;
          constraints.set(k, j, new Q(a.coeff(4 * i).subtract(a.coeff(i).multiply(factor))));
        }
      }
    }
    if (initializing) {
      final DefaultMatrix<Q> rhs = new DefaultMatrix<>(r + 1, 1, Q.ZERO);
      rhs.set(0, 0, new Q(scale));
      if (!new MatrixField<>(r + 1, Rationals.SINGLETON).reduce(constraints, rhs)) {
        throw new ArithmeticException("Singular theta coefficient system");
      }
      for (int j = 0; j <= r; ++j) {
        mWeights[j] = rhs.get(j, 0);
      }
    }
    mPrecision = precision;
  }

  @Override
  public Z next() {
    if (++mN > mPrecision) {
      expand(2 * mPrecision, 0);
    }
    Q result = Q.ZERO;
    for (int j = 0; j < mWeights.length; ++j) {
      result = result.add(mWeights[j].multiply(mBasis.get(j).coeff(mN)));
    }
    if (!result.isInteger()) {
      throw new ArithmeticException("Scale does not give integral theta coefficients");
    }
    return result.toZ();
  }
}
