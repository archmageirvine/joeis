package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Numerators or denominators of the triangular power-evaluation transform.
 * @author Gregory Morse
 */
public class PowerEvaluationCoefficients extends Sequence0 {

  private final Z mBase;
  private final boolean mDenominator;
  private final List<Q> mCoefficients = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param base base of the target geometric sequence
   * @param denominator return denominators instead of numerators
   */
  protected PowerEvaluationCoefficients(final int base, final boolean denominator) {
    mBase = Z.valueOf(base);
    mDenominator = denominator;
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    Q sum = Q.ZERO;
    for (int k = n - 1; k >= 0; --k) {
      sum = sum.multiply(n).add(mCoefficients.get(k));
    }
    final Q value = new Q(mBase.pow(n)).subtract(sum).divide(Z.valueOf(n).pow(n));
    mCoefficients.add(value);
    return mDenominator ? value.den() : value.num();
  }
}
