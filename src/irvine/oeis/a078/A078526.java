package irvine.oeis.a078;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a077.A077483;

/**
 * A078526 Probability P(n) of the occurrence of a 2D self-trapping walk of length n.
 * @author Gregory Morse
 */
public class A078526 extends A077483 {

  private int mN = 6;

  @Override
  public Z next() {
    ++mN;
    final Q p = probability().multiply(Z.THREE.pow(mN - 1));
    final long e = mN - Z.valueOf(4L * mN + 1).sqrt().longValueExact() - 3;
    return p.num().shiftLeft(e - p.den().getLowestSetBit());
  }
}
