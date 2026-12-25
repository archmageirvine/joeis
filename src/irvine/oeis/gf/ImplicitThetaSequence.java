package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of an implicitly specified bilateral theta series.
 * @author Gregory Morse
 */
public class ImplicitThetaSequence extends AbstractSequence {

  /** Forms of the bilateral identity. */
  protected enum Kind {
    /** Signed triangular weights with linear exponents of A. */
    SIGNED_LINEAR,
    /** Signed triangular weights with triangular exponents of A. */
    SIGNED_TRIANGULAR,
    /** Triangular exponents with x replaced by -x. */
    ALTERNATING_ARGUMENT
  }

  private final int mValuation;
  private final Kind mKind;
  private final Z mLeading;
  private final int mTargetDegree;
  private final int mTargetMagnitude;
  private final List<Z> mCoefficients = new ArrayList<>();
  private final Map<Integer, List<Z>> mPowers = new HashMap<>();

  /**
   * Construct the series.
   * @param valuation lowest power of x in A
   * @param kind identity to solve
   * @param leading leading coefficient of A
   * @param targetDegree degree of the monomial on the left
   * @param targetMagnitude magnitude of its coefficient
   */
  protected ImplicitThetaSequence(final int valuation, final Kind kind, final int leading,
                                 final int targetDegree, final int targetMagnitude) {
    super(valuation);
    mValuation = valuation;
    mKind = kind;
    mLeading = Z.valueOf(leading);
    mTargetDegree = targetDegree;
    mTargetMagnitude = targetMagnitude;
  }

  // If C=B^p, comparing B*C'=p*B'*C gives the coefficient recurrence below.
  private Z power(final int n, final int p) {
    if (p == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (p == 1) {
      return mCoefficients.get(n);
    }
    final List<Z> row = mPowers.computeIfAbsent(p, k -> {
      final List<Z> r = new ArrayList<>();
      r.add(k < 0 ? Z.ONE : mLeading.pow(k));
      return r;
    });
    while (row.size() <= n) {
      final int j = row.size();
      Z total = Z.ZERO;
      for (int k = 1; k <= j; ++k) {
        final long multiplier = ((long) p + 1) * k - j;
        if (multiplier != 0) {
          total = total.add(mCoefficients.get(k).multiply(row.get(j - k)).multiply(multiplier));
        }
      }
      row.add(total.divide(mLeading.multiply(j)));
    }
    return row.get(n);
  }

  private Z shiftedPower(final int n, final long shift, final int p) {
    final long degree = n - shift - (long) mValuation * p;
    return degree < 0 ? Z.ZERO : power((int) degree, p);
  }

  private Z triangularTerms(final int n) {
    Z total = Z.ZERO;
    // The pair of terms at x^0 is 1 +/- A; its A term is solved separately.
    for (int k = 1; ; ++k) {
      final long shift = (long) k * (k + 1) / 2;
      if (shift > n) {
        return total;
      }
      final Z value;
      final boolean subtract;
      if (mKind == Kind.SIGNED_LINEAR) {
        value = shiftedPower(n, shift, -k).subtract(shiftedPower(n, shift, k + 1));
        subtract = (k & 1) != 0;
      } else {
        final Z lo = shiftedPower(n, shift, k * (k - 1) / 2);
        final Z hi = shiftedPower(n, shift, (k + 1) * (k + 2) / 2);
        if (mKind == Kind.SIGNED_TRIANGULAR) {
          value = lo.subtract(hi);
          subtract = (k & 1) != 0;
        } else {
          value = lo.add(hi);
          subtract = (shift & 1) != 0;
        }
      }
      total = subtract ? total.subtract(value) : total.add(value);
    }
  }

  @Override
  public Z next() {
    final int i = mCoefficients.size();
    final Z term;
    if (i == 0) {
      term = mLeading;
    } else {
      final int n = i + mValuation;
      final Z target = n == mTargetDegree ? Z.valueOf(mTargetMagnitude) : Z.ZERO;
      final Z sum = triangularTerms(n);
      term = mKind == Kind.ALTERNATING_ARGUMENT ? target.subtract(sum) : sum.add(target);
    }
    mCoefficients.add(term);
    return term;
  }
}
