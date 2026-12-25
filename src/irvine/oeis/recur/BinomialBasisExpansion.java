package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients in a basis of shifted inverse binomial powers.
 * @author Gregory Morse
 */
public class BinomialBasisExpansion extends AbstractSequence {

  private final IntFunction<Z> mExponent;
  private final boolean mNumerator;
  private final IntPredicate mTarget;
  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mExponents = new ArrayList<>();
  private final List<Z> mCoefficients = new ArrayList<>();

  /**
   * Expand a series with coefficients 0 or 1 in the basis x^k (1+x)^(-e(k)),
   * optionally multiplied by 1-x.
   * @param offset first sequence index, with all earlier coefficients zero
   * @param exponent e(k)
   * @param numerator true to multiply each basis series by 1-x
   * @param target indices of the nonzero coefficients of the target series
   */
  protected BinomialBasisExpansion(final int offset, final IntFunction<Z> exponent, final boolean numerator,
                                   final IntPredicate target) {
    super(offset);
    mExponent = exponent;
    mNumerator = numerator;
    mTarget = target;
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    final int index = n + getOffset();
    Z result = mTarget.test(index) ? Z.ONE : Z.ZERO;
    for (int k = 0; k < n; ++k) {
      final int gap = n - k;
      final Z prev = mCoefficients.get(k);
      final Z coeff = prev.multiply(mExponents.get(k).add(gap - 1L)).divide(-gap);
      mCoefficients.set(k, coeff);
      result = result.subtract(mTerms.get(k).multiply(mNumerator ? coeff.subtract(prev) : coeff));
    }
    mTerms.add(result);
    mExponents.add(mExponent.apply(index));
    mCoefficients.add(Z.ONE);
    return result;
  }
}
