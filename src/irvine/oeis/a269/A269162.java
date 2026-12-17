package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A269162 a(0) = 0, for n &gt; 0, a(n) = the least (necessarily also unique) k such that A269160(k) = n, or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A269162 extends Sequence0 implements DirectSequence {

  private final A269160 mRule = new A269160();
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z a(final Z n) {
    // Each bit is forced by the corresponding output and the two lower
    // input bits. A nonzero input gains exactly two bits under Rule 30.
    Z k = Z.ZERO;
    for (int i = 0; i < n.bitLength() - 2; ++i) {
      if (n.testBit(i) != ((i > 0 && k.testBit(i - 1)) || (i > 1 && k.testBit(i - 2)))) {
        k = k.setBit(i);
      }
    }
    return mRule.a(k).equals(n) ? k : Z.ZERO;
  }
}
