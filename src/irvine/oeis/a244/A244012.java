package irvine.oeis.a244;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A244012 Numerators of rational approximations to sqrt(7) obtained from Newton's method.
 * @author Gregory Morse
 */
public class A244012 extends Sequence0 {

  private final Q mRadicand;
  private final boolean mDenominator;
  private Q mX = null;

  /**
   * Construct a sequence of Newton approximants starting at 2.
   * @param radicand number whose square root is approximated
   * @param denominator return denominators instead of numerators
   */
  protected A244012(final int radicand, final boolean denominator) {
    mRadicand = new Q(radicand);
    mDenominator = denominator;
  }

  /** Construct the sequence. */
  public A244012() {
    this(7, false);
  }

  @Override
  public Z next() {
    mX = mX == null ? Q.TWO : mX.add(mRadicand.divide(mX)).divide(2);
    return mDenominator ? mX.den() : mX.num();
  }
}
