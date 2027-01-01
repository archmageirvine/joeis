package irvine.oeis.a099;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A099966 Sequence of the next-to-last entries in the rows of A099964.
 * @author Gregory Morse
 */
public class A099966 extends Sequence1 {

  private final Sequence mSeq = new A099964().skip();
  private long mN;
  private long mLength = 1;

  @Override
  public Z next() {
    while (true) {
      if (Predicates.TRIANGULAR.is(++mN)) {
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
