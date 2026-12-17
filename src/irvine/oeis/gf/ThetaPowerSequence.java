package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * Powers of the Jacobi theta series and theta series of the D lattices.
 * @author Gregory Morse
 */
public class ThetaPowerSequence extends Sequence0 implements DirectSequence {

  /** Choice of series. */
  protected enum SeriesType {
    /** Power of theta_3. */
    POWER,
    /** Dual D lattice: vectors with coordinates of the same parity. */
    DUAL,
    /** Nonnegative lattice points in a closed ball of integer radius. */
    BALL
  }

  private final int mPower;
  private final SeriesType mType;
  private final int mStep;
  private final List<Z> mSquares = new ArrayList<>();
  private final List<Z> mTriangles = new ArrayList<>();
  private final List<Z> mBalls = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param power exponent or dimension
   * @param type choice of series
   * @param step spacing of coefficients
   */
  protected ThetaPowerSequence(final int power, final SeriesType type, final int step) {
    mPower = power;
    mType = type;
    mStep = step;
    mBalls.add(Z.ONE);
    mSquares.add(Z.ONE);
    mTriangles.add(Z.ONE);
  }

  private Z coeff(final List<Z> terms, final int n, final boolean triangular) {
    // For B = F^p use F B' = p F' B. Only the nonzero terms of F contribute.
    while (terms.size() <= n) {
      final int k = terms.size();
      Z sum = Z.ZERO;
      for (long j = 1; ; ++j) {
        final long d = triangular ? j * (j + 1) / 2 : j * j;
        if (d > k) {
          break;
        }
        sum = sum.add(terms.get(k - (int) d).multiply((mPower + 1L) * d - k));
      }
      terms.add((triangular || mType == SeriesType.BALL ? sum : sum.multiply2()).divide(k));
    }
    return terms.get(n);
  }

  @Override
  public Z a(final long n) {
    final int k = Math.toIntExact(Math.multiplyExact(mStep, n));
    if (mType == SeriesType.BALL) {
      // Sum the unsigned square coefficients over successive shells.
      while (mBalls.size() <= k) {
        final int radius = mBalls.size();
        final int limit = Math.multiplyExact(radius, radius);
        Z total = mBalls.get(radius - 1);
        while (mSquares.size() <= limit) {
          total = total.add(coeff(mSquares, mSquares.size(), false));
        }
        mBalls.add(total);
      }
      return mBalls.get(k);
    }
    if (mType != SeriesType.DUAL) {
      return coeff(mSquares, k, false);
    }
    // Even squares are 4*j^2; odd squares are 1 + 8*T_j with two choices of sign.
    final Z even = k % 4 == 0 ? coeff(mSquares, k / 4, false) : Z.ZERO;
    final int r = k - mPower;
    return r >= 0 && r % 8 == 0 ? even.add(coeff(mTriangles, r / 8, true).shiftLeft(mPower)) : even;
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
