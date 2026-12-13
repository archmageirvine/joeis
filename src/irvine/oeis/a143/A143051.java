package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A143051 Smallest number not occurring earlier and smaller than the largest square so far, the next square if no such number exists.
 * @author Gregory Morse
 */
public class A143051 extends Sequence0 implements DirectSequence {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z a(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    final Z k = n.subtract(1);
    final Z[] s = k.sqrtAndRemainder();
    return s[1].isZero() ? s[0].add(1).square() : k;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
