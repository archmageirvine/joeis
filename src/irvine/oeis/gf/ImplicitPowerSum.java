package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Solve a power sum in the differences B(k,x) - A(x), isolating the
 * unique linear occurrence of each new coefficient of A.
 * @author Gregory Morse
 */
public class ImplicitPowerSum extends AbstractSequence {

  /** Forms of the summand, with D = B(k,x) - A(x). */
  public enum Form {
    /** D^k. */
    POWER,
    /** x^k D^k. */
    SHIFTED,
    /** x^k D^(k+1). */
    RAISED
  }

  /** Source of coefficients of the known series. */
  public interface Series {
    /**
     * Return the coefficient of degree n in B(k,x).
     * @param k summand index
     * @param n degree
     * @return coefficient
     */
    Z coeff(int k, int n);
  }

  private final List<Z> mA = new ArrayList<>();
  private final List<Power> mPowers = new ArrayList<>();
  private final Form mForm;
  private final Series mSeries;
  private final IntFunction<Z> mWeight;

  /**
   * Solve for a sum with constant right hand side.
   * @param form summand form
   * @param series known series with constant term one and nonvanishing leading difference for nonlinear terms
   * @param weight multiplier of each summand, normalized to one at the linear term
   */
  public ImplicitPowerSum(final Form form, final Series series, final IntFunction<Z> weight) {
    super(form == Form.RAISED ? 1 : 0);
    mForm = form;
    mSeries = series;
    mWeight = weight;
    if (form == Form.RAISED) {
      mA.add(Z.ZERO);
    }
  }

  private final class Power {
    private final int mK;
    private final int mExponent;
    private final Z mFactor;
    private final List<Z> mBase = new ArrayList<>();
    private final List<Z> mCoeffs = new ArrayList<>();

    private Power(final int k) {
      mK = k;
      mExponent = mForm == Form.RAISED ? k + 1 : k;
      mFactor = mWeight.apply(k);
    }

    private Z term(final int degree) {
      // Remove the initial x when B and A have equal constant terms.
      final int n = degree - (mForm == Form.SHIFTED ? 2 * mK : mK);
      final int j = mForm == Form.RAISED ? n : n + 1;
      mBase.add(mSeries.coeff(mK, j).subtract(mA.get(j)));
      // For P = F^r, compare coefficients in F P' = r F' P.
      Z value = Z.ZERO;
      if (n == 0) {
        value = mBase.get(0).pow(mExponent);
      } else {
        for (int i = 1; i <= n; ++i) {
          value = value.add(mBase.get(i).multiply(mCoeffs.get(n - i)).multiply((mExponent + 1L) * i - n));
        }
        value = value.divide(mBase.get(0).multiply(n));
      }
      mCoeffs.add(value);
      return value.multiply(mFactor);
    }
  }

  @Override
  public Z next() {
    final int n = mA.size();
    final int first = mForm == Form.RAISED ? 0 : 1;
    final int limit = mForm == Form.SHIFTED ? (n + 1) / 2 : n;
    if (limit > first + mPowers.size()) {
      mPowers.add(new Power(limit));
    }
    Z sum = mSeries.coeff(first, n);
    for (final Power power : mPowers) {
      sum = sum.add(power.term(mForm == Form.SHIFTED ? n + 1 : n));
    }
    mA.add(sum);
    return sum;
  }
}
