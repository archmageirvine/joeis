package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a033.A033676;

/**
 * A056737 Minimum nonnegative integer m such that n = k*(k+m) for some positive integer k.
 * @author Georg Fischer
 */
public class A056737 extends Sequence1 implements DirectSequence {

  private final A033676 mLower = new A033676();
  private long mN = 0;

  @Override
  public Z a(final Z n) {
    final Z d = mLower.a(n);
    return n.divide(d).subtract(d);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
