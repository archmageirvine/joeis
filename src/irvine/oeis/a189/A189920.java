package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003714;

/**
 * A189920 Zeckendorf representation of natural numbers.
 * @author Sean A. Irvine
 */
public class A189920 extends Sequence1 {

  private final Sequence mSeq = new A003714().skip();
  private Z mA = Z.ZERO;
  private int mM = 0;

  @Override
  public Z next() {
    if (--mM < 0) {
      mA = mSeq.next();
      mM = mA.bitLength() - 1;
    }
    return mA.testBit(mM) ? Z.ONE : Z.ZERO;
  }
}
