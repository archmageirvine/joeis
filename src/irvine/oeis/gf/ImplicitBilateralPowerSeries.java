package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of bilateral implicit series with linear determination of each new term.
 * @author Gregory Morse
 */
public class ImplicitBilateralPowerSeries extends Sequence0 {
  /** Forms of the positive and negative summands. */
  public enum Form {
    /** A380681 and its parameter family. */
    PARAMETER,
    /** A380676. */
    ALTERNATING,
    /** A380677. */
    DIFFERENCE,
    /** A380712. */
    RECIPROCAL
  }

  private final Form mForm;
  private final int mParameter;
  private final List<Z> mA = new ArrayList<>();
  private final List<Power> mPositive = new ArrayList<>();
  private final List<Power> mNegative = new ArrayList<>();
  private final List<Z> mReciprocalTail = new ArrayList<>();

  /**
   * Choose the summand family.
   * @param form summand form
   * @param parameter exponent multiplier in the parameter family
   */
  protected ImplicitBilateralPowerSeries(final Form form, final int parameter) {
    mForm = form;
    mParameter = parameter;
    mA.add(Z.ONE);
    mReciprocalTail.add(Z.ONE);
  }

  private final class Power {
    private final int mK;
    private final int mExponent;
    private final boolean mInverse;
    private final List<Z> mValues = new ArrayList<>();

    private Power(final int k, final int exponent, final boolean inverse) {
      mK = k;
      mExponent = exponent;
      mInverse = inverse;
      mValues.add(Z.ONE);
    }

    private Z base(final int i) {
      if (mInverse) {
        return mForm == Form.DIFFERENCE ? mA.get(i - mK).negate() : mA.get(i - mK);
      }
      final Z value = mA.get(i);
      return i != mK ? value : mForm == Form.DIFFERENCE ? value.subtract(1) : value.add(1);
    }

    private Z term(final int n) {
      while (mValues.size() <= n) {
        final int d = mValues.size();
        Z sum = Z.ZERO;
        // For P=F^r with F(0)=1, use F P' = r F' P.
        for (int i = mInverse ? mK : 1; i <= d; ++i) {
          final long factor = (mExponent + 1L) * i - d;
          if (factor != 0) {
            sum = sum.add(base(i).multiply(mValues.get(d - i)).multiply(factor));
          }
        }
        mValues.add(sum.divide(d));
      }
      return mValues.get(n);
    }
  }

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    if (n == 0) {
      return Z.ONE;
    }
    mA.add(Z.ZERO);
    final boolean parameter = mForm == Form.PARAMETER;
    final int multiplier = parameter ? mParameter : mForm == Form.ALTERNATING ? 1 : 2;
    final int degree = n + (parameter ? 1 : 0);
    Z known = Z.ZERO;
    for (int k = 1; (long) multiplier * k <= degree; ++k) {
      final int exponent = parameter ? mParameter * k : mForm == Form.RECIPROCAL ? k - 1 : 3 * k + 1;
      if (mPositive.size() < k) {
        mPositive.add(new Power(k, exponent, false));
      }
      final boolean positive = mForm == Form.DIFFERENCE || mForm == Form.RECIPROCAL ? (k & 1) == 1 : (k & 1) == 0;
      known = known.signedAdd(positive, mPositive.get(k - 1).term(degree - multiplier * k));
    }
    for (int k = 1; ; ++k) {
      final long shift = parameter ? (long) mParameter * k * (k - 1)
        : mForm == Form.ALTERNATING ? (long) k * (3L * k - 2)
        : (mForm == Form.RECIPROCAL ? 1L : 3L) * k * (k - 1);
      if (shift > degree) {
        break;
      }
      final int exponent = parameter ? -mParameter * k : mForm == Form.RECIPROCAL ? -k - 1 : 1 - 3 * k;
      if (mNegative.size() < k) {
        mNegative.add(new Power(k, exponent, true));
      }
      final boolean positive = mForm == Form.DIFFERENCE || (k & 1) == (mForm == Form.RECIPROCAL ? 1 : 0);
      known = known.signedAdd(positive, mNegative.get(k - 1).term(degree - (int) shift));
    }
    final Z result;
    if (parameter) {
      final Z[] division = known.negate().divideAndRemainder(Z.valueOf(mParameter));
      if (!division[1].isZero()) {
        throw new ArithmeticException("Nonintegral solution coefficient");
      }
      result = division[0];
      // In the k=-1 power the zero placeholder was used in coefficient n+1.
      final List<Z> first = mNegative.get(0).mValues;
      first.set(degree, first.get(degree).subtract(result.multiply(mParameter)));
    } else if (mForm == Form.RECIPROCAL) {
      // Remove the n=0 summand -1/(1+A). With the remaining sum H,
      // the equation is (1+A)*(2H-1)=2 and the new term is linear.
      mReciprocalTail.add(known);
      Z total = known.multiply2();
      for (int k = 1; k < n; ++k) {
        total = total.add(mReciprocalTail.get(k).multiply(mA.get(n - k)));
      }
      result = total.multiply2().negate();
    } else {
      result = mForm == Form.ALTERNATING ? known.negate() : known;
    }
    mA.set(n, result);
    return result;
  }
}
