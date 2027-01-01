package irvine.oeis.a126;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A126575 a(n) = numerator of the sum of reciprocals of the terms in n-th row of triangle A126571.
 * @author Gregory Morse
 */
public class A126575 extends Sequence1 {

  private final A126571 mSeq = new A126571();
  private long mN = 0;
  protected Q mSum;

  @Override
  public Z next() {
    mSum = Q.ZERO;
    ++mN;
    for (long k = 0; k < mN; ++k) {
      mSum = mSum.add(new Q(1, mSeq.next()));
    }
    return mSum.num();
  }
}
