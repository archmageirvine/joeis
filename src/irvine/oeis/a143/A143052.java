package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A143052 Inverse permutation to A143051.
 * @author Gregory Morse
 */
public class A143052 extends Sequence0 implements DirectSequence {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z a(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    final Z[] s = n.sqrtAndRemainder();
    return s[1].isZero() ? s[0].subtract(1).square().add(1) : n.add(1);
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
