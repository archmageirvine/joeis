package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003961;

/**
 * A387413 The length of binary expansion of n minus the length of the maximal common prefix of the binary expansions of n and A003961(n), where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A387413 extends Sequence1 {

  private final A003961 mShift = new A003961();
  private long mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final Z s = mShift.next();
    return Z.valueOf(n.xor(s.shiftRight(s.bitLength() - n.bitLength())).bitLength());
  }
}
