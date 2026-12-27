package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A357431 Triangle read by rows where each term in row n is the next greater multiple of n..1.
 * @author Gregory Morse
 */
public class A357431 extends Sequence1 {

  private final boolean mQuotient;
  private long mN;
  private long mK;
  private Z mT = Z.ZERO;

  protected A357431(final boolean quotient) {
    mQuotient = quotient;
  }

  @Override
  public Z next() {
    if (mK == 0) {
      mK = ++mN;
      mT = Z.ZERO;
    }
    final Z q = mT.divide(mK).add(1);
    mT = q.multiply(mK--);
    return mQuotient ? q : mT;
  }

  /** Construct the sequence. */
  public A357431() {
    this(false);
  }
}
