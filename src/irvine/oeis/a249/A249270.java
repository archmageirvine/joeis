package irvine.oeis.a249;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;

/**
 * A249270 Decimal expansion of lim_{n-&gt;oo} (1/n)*Sum_{k=1..n} smallest prime not dividing k.
 * @author Gregory Morse
 */
public class A249270 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A249270() {
    super(new PrimeSeries(1));
  }

  /**
   * Choose a primorial-denominator series.
   * @param kind 0 for A340469, 1 for A249270, or 2 for A381113
   */
  protected A249270(final int kind) {
    super(new PrimeSeries(kind));
  }

  private static final class PrimeSeries extends CR {
    private final Fast mPrimes = new Fast();
    private final int mKind;
    private Z mP = Z.ONE;
    private Z mSum = Z.ZERO;
    private Z mDenominator = Z.ONE;
    private Z mLast = Z.ZERO;
    private Z mPrimeSum = Z.ZERO;

    private PrimeSeries(final int kind) {
      mKind = kind;
    }

    @Override
    protected Z approximate(final int precision) {
      // For p >= 11 Bertrand bounds each following term by half of
      // its predecessor. In mode 2 the additional factor grows by at
      // most 1 + (p - 1)/13, since sum_{q < p}(q - 1) >= 13.
      // Thus the entire remaining tail is bounded by the last term.
      while (mP.compareTo(Z.valueOf(11)) < 0
          || mLast.shiftLeft(Math.max(0, 2 - precision))
            .compareTo(mDenominator.shiftLeft(Math.max(0, precision - 2))) > 0) {
        mP = mPrimes.nextPrime(mP);
        final Z p1 = mP.subtract(1);
        final Z term = mKind == 2 ? p1.multiply(mPrimeSum) : mP.subtract(mKind == 0 ? 2 : 1);
        mLast = term.multiply(mP);
        mSum = mSum.multiply(mP).add(mLast);
        mDenominator = mDenominator.multiply(mP);
        mPrimeSum = mPrimeSum.add(p1);
      }
      // Rounding error is at most 1/2 ulp and the tail at most 1/4 ulp.
      final Z num = mSum.shiftLeft(Math.max(0, -precision));
      final Z den = mDenominator.shiftLeft(Math.max(0, precision));
      return num.multiply2().add(den).divide(den.multiply2());
    }
  }
}
