package irvine.oeis.a129;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A129660 Numerators of the Engel partial sums for L(3, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A129660 extends Sequence0 {

  private final Sequence mTerms;
  private final boolean mProduct;
  private final boolean mAlternating;
  private final boolean mNumerator;
  private Z mDen = Z.ONE;
  private Q mSum = null;

  /** Construct the sequence. */
  public A129660() {
    this(new A129409(), true, false, true);
  }

  /**
   * Construct the partial sums.
   * @param terms denominators or successive denominator factors
   * @param product accumulate the denominator factors
   * @param alternating alternate signs starting with a positive term
   * @param numerator return numerators rather than denominators
   */
  protected A129660(final Sequence terms, final boolean product, final boolean alternating, final boolean numerator) {
    mTerms = terms;
    mProduct = product;
    mAlternating = alternating;
    mNumerator = numerator;
  }

  @Override
  public Z next() {
    if (mSum == null) {
      mSum = Q.ZERO;
    } else {
      mDen = mProduct ? mDen.multiply(mTerms.next()) : mTerms.next();
      mSum = mSum.add(new Q(Z.ONE, mDen));
      if (mAlternating) {
        mDen = mDen.negate();
      }
    }
    return mNumerator ? mSum.num() : mSum.den();
  }
}
