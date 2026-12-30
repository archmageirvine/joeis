package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a167.A167865;

/**
 * A122651 Number of partitions of n into distinct parts, with each part divisible by the next.
 * @author Gregory Morse
 */
public class A122651 extends Sequence0 {

  private final A167865 mSeq = new A167865();
  private Z mPrev = Z.ZERO;

  @Override
  public Z next() {
    final Z prev = mPrev;
    mPrev = mSeq.next();
    return mPrev.add(prev);
  }
}
