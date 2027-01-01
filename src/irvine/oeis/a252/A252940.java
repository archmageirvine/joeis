package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A252940 Run lengths of A252939.
 * @author Gregory Morse
 */
public class A252940 extends Sequence1 {

  private final A252939 mSeq = new A252939();
  private Z mNext;

  @Override
  public Z next() {
    final Z v = mNext == null ? mSeq.next() : mNext;
    long count = 1;
    while (v.equals(mNext = mSeq.next())) {
      ++count;
    }
    return Z.valueOf(count);
  }
}
