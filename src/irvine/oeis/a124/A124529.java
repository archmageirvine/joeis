package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A124529 a(n) = Sum_{k=0..n} k!*A124526(n+k,k) for n&gt;=0.
 * @author Gregory Morse
 */
public class A124529 extends Sequence0 {

  private final DirectSequence mSeq = DirectSequence.create(new A124526());
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long k = 0; k <= mN; ++k) {
      final long r = mN + k;
      final long start = ((r + 1) / 2) * (r / 2 + 1);
      sum = sum.add(Functions.FACTORIAL.z(k).multiply(mSeq.a(start + k)));
    }
    return sum;
  }
}
