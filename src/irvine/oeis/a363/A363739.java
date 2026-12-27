package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a349.A349929;

/**
 * A363739 a(n) is the length of the n-th run of identical terms of A349509.
 * @author Gregory Morse
 */
public class A363739 extends Sequence1 {

  private final Sequence mThrees = new A349929();
  private Z mPrevious = Z.ZERO;
  private boolean mThree = true;

  @Override
  public Z next() {
    mThree = !mThree;
    if (mThree) {
      return Z.ONE;
    }
    // Positions of 3 are multiples of 3, so every run of 3 has length one.
    final Z next = mThrees.next();
    final Z gap = next.subtract(mPrevious).subtract(1);
    mPrevious = next;
    return gap;
  }
}
