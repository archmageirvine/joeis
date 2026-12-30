package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A118823 Denominators of the convergents of the 2-adic continued fraction of zero given by A118821.
 * @author Gregory Morse
 */
public class A118823 extends Sequence1 {

  private final Sequence mSeq;
  private Z mPrevious = Z.ONE;
  private Z mCurrent = Z.ZERO;

  /**
   * Construct the signed denominators without normalizing the convergents.
   * @param seq partial quotients
   */
  protected A118823(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A118823() {
    this(new A118821());
  }

  @Override
  public Z next() {
    final Z next = mCurrent.multiply(mSeq.next()).add(mPrevious);
    mPrevious = mCurrent;
    mCurrent = next;
    return next;
  }
}
