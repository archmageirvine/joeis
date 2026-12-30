package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A367084 Indices k such that A367083(k) and A367083(k+1) are both odd.
 * @author Gregory Morse
 */
public class A367084 extends Sequence0 {

  private final A367083 mSeq = new A367083();
  private boolean mOdd;
  private long mN = -2;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final boolean prev = mOdd;
      mOdd = mSeq.next().isOdd();
      if (prev && mOdd) {
        return Z.valueOf(mN);
      }
    }
  }
}
