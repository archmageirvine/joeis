package irvine.math.series;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Compose exp, sin, cos, sinh or cosh with a series of zero constant term.
 * Integrate the chain rule one coefficient at a time instead of rebuilding
 * every power of the argument for each coefficient.
 * @author Gregory Morse
 */
final class TaylorComposition extends AbstractInfiniteSeries<Q> {

  private final Series<Q> mArg;
  // Scale by n! so that compositions of integral exponential generating
  // functions need only integer arithmetic in the convolution.
  private final List<Q> mArguments = new ArrayList<>();
  private final List<Q> mValues = new ArrayList<>();
  private final List<Q> mPartner;
  private final boolean mNegateValue;
  private final boolean mNegatePartner;

  TaylorComposition(final RationalSeriesEnum function, final Series<Q> arg) {
    mArg = arg;
    final boolean odd = function == RationalSeriesEnum.SIN || function == RationalSeriesEnum.SINH;
    mNegateValue = function == RationalSeriesEnum.COS;
    mNegatePartner = function == RationalSeriesEnum.SIN;
    mValues.add(odd ? Q.ZERO : Q.ONE);
    if (function == RationalSeriesEnum.EXP) {
      mPartner = mValues;
    } else {
      mPartner = new ArrayList<>();
      mPartner.add(odd ? Q.ONE : Q.ZERO);
    }
  }

  @Override
  public Q coeff(final long n) {
    final int index = Math.toIntExact(n);
    while (mValues.size() <= index) {
      final int k = mValues.size();
      mArguments.add(mArg.coeff(k).multiply(Functions.FACTORIAL.z(k)));
      Q value = Q.ZERO;
      Z binomial = Z.ONE;
      Q partner = Q.ZERO;
      for (int j = 1; j <= k; ++j) {
        // (f(g))' = g' f'(g); the weight is binomial(k-1, j-1).
        final Q derivative = mArguments.get(j - 1).multiply(binomial);
        binomial = binomial.multiply(k - j).divide(j);
        if (!derivative.isZero()) {
          value = value.add(derivative.multiply(mPartner.get(k - j)));
          if (mPartner != mValues) {
            partner = partner.add(derivative.multiply(mValues.get(k - j)));
          }
        }
      }
      mValues.add(mNegateValue ? value.negate() : value);
      if (mPartner != mValues) {
        mPartner.add(mNegatePartner ? partner.negate() : partner);
      }
    }
    return mValues.get(index).divide(Functions.FACTORIAL.z(index));
  }
}
