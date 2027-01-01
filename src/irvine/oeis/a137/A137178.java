package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A137178 a(n) = sum_(1..n) [S2(n)mod 2 - floor(5*S2(n)/7)mod 2], where S2(n) = binary weight of n.
 * @author Gregory Morse
 */
public class A137178 extends Sequence0 {

  private long mN = -1;
  private long mSum = 0;

  @Override
  public Z next() {
    final int w = Long.bitCount(++mN);
    mSum += (w & 1) - (5 * w / 7 & 1);
    return Z.valueOf(mSum);
  }
}
