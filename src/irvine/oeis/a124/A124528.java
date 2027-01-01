package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A124528 a(n) = Sum_{k=0..n} 2^k*A124526(n,k) for n&gt;=0.
 * @author Gregory Morse
 */
public class A124528 extends Sequence0 {

  private final A124526 mSeq = new A124526();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long k = 0; k <= mN / 2; ++k) {
      sum = sum.add(mSeq.next().shiftLeft(k));
    }
    return sum;
  }
}
