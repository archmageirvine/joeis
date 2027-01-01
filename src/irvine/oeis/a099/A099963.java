package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A099963 Sequence of the next-to-last entries in the rows of A099961.
 * @author Gregory Morse
 */
public class A099963 extends Sequence0 {

  private final Sequence mSeq = new A099961().skip();
  private long mN;
  private long mLength = 1;

  @Override
  public Z next() {
    while (true) {
      if (++mN % 3 == 2) {
        ++mLength;
      }
      if (mLength > 1) {
        final Z res = mSeq.skip(mLength - 2).next();
        mSeq.next();
        return res;
      }
      mSeq.next();
    }
  }
}
