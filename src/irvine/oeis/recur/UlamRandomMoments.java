package irvine.oeis.recur;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Second-moment recurrences for Ulam's history-dependent random sequence.
 * @author Gregory Morse
 */
public class UlamRandomMoments extends Sequence1 {

  private final boolean mAuxiliary;
  private final boolean mDenominator;
  private long mN = 0;
  private Q mMoment = Q.ONE;
  private Q mAlpha = Q.ZERO;
  private Q mMomentSum = Q.ONE;
  private Q mAlphaSum = Q.ZERO;

  /**
   * Construct the sequence.
   * @param auxiliary select alpha rather than the second moment
   * @param denominator select the denominator rather than the numerator
   */
  protected UlamRandomMoments(final boolean auxiliary, final boolean denominator) {
    mAuxiliary = auxiliary;
    mDenominator = denominator;
  }

  @Override
  public Z next() {
    if (mN > 0) {
      final Q common = mMoment.add(mMomentSum.divide(mN));
      final Q moment = common.add(mMoment.add(mAlpha).multiply(2).divide(mN));
      mAlpha = common.add(mAlpha).add(mAlphaSum.multiply(2).divide(mN));
      mMoment = moment;
      mMomentSum = mMomentSum.add(mMoment);
      mAlphaSum = mAlphaSum.add(mAlpha);
    }
    ++mN;
    final Q value = mAuxiliary ? mAlpha : mMoment;
    return mDenominator ? value.den() : value.num();
  }
}
