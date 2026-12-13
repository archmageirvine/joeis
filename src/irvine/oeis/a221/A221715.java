package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a114.A114183;

/**
 * A221715 Start of n-th doubling run in A114183.
 * @author Gregory Morse
 */
public class A221715 extends Sequence1 {

  private final A114183 mSeq = new A114183();
  private Z mNext = mSeq.next();
  protected long mLength;

  @Override
  public Z next() {
    final Z start = mNext;
    Z v;
    mLength = 0;
    do {
      v = mNext;
      mNext = mSeq.next();
      ++mLength;
    } while (mNext.equals(v.multiply2()));
    return start;
  }
}
