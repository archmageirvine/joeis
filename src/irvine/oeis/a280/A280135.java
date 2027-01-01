package irvine.oeis.a280;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A280135 Negative continued fraction of Pi (also called negative continued fraction expansion of Pi).
 * @author Gregory Morse
 */
public class A280135 extends Sequence1 {

  private final CertifiedContinuedFractionSequence mCf;
  private Z mTwos = Z.ZERO;
  private boolean mFirst = true;

  /**
   * Construct the negative continued fraction.
   * @param x positive irrational number
   */
  protected A280135(final CR x) {
    mCf = new CertifiedContinuedFractionSequence(0, x);
  }

  /** Construct the sequence. */
  public A280135() {
    this(CR.PI);
  }

  @Override
  public Z next() {
    // Replace each odd-indexed partial quotient b by a run of b - 1 twos.
    if (mTwos.signum() > 0) {
      mTwos = mTwos.subtract(1);
      return Z.TWO;
    }
    final Z term = mCf.next().add(mFirst ? 1 : 2);
    mFirst = false;
    mTwos = mCf.next().subtract(1);
    return term;
  }
}
