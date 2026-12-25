package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Moments of scaled Chebyshev polynomials of the first kind.
 * @author Gregory Morse
 */
public class ChebyshevMomentSequence extends Sequence0 {

  private final ChebyshevPolynomials mChebyshev = new ChebyshevPolynomials(1);
  private final List<Z> mMoments = new ArrayList<>();
  private final Sequence mSource;
  private final Z mScale;
  private final int mStep;

  /**
   * Construct the transform, evaluating the moments of scale^n T_n(x/scale).
   * @param source moments at powers 0, step, 2 step, ...
   * @param scale scaling factor
   * @param step degree step (1, or 2 for even orders)
   */
  protected ChebyshevMomentSequence(final Sequence source, final int scale, final int step) {
    mSource = source;
    mScale = Z.valueOf(scale);
    mStep = step;
  }

  @Override
  public Z next() {
    final int n = mMoments.size() * mStep;
    mMoments.add(mSource.next());
    final Polynomial<Z> p = mChebyshev.getValue(n);
    Z sum = Z.ZERO;
    for (int k = n; k >= 0; k -= mStep) {
      final Z c = p.coeff(k);
      if (!c.isZero()) {
        sum = sum.add(c.multiply(mScale.pow(n - k)).multiply(mMoments.get(k / mStep)));
      }
    }
    return sum;
  }
}
