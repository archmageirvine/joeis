package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a007.A007489;

/**
 * A283984 Sums of distinct nonzero terms of A007489: a(n) = Sum_{k&gt;=0} A030308(n,k)*A007489(1+k).
 * @author Gregory Morse
 */
public class A283984 extends Sequence0 {
  private final DirectSequence mParts = DirectSequence.create(new A007489());
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z sum = Z.ZERO;
    for (int k = 0; k < mN.bitLength(); ++k) {
      if (mN.testBit(k)) {
        sum = sum.add(mParts.a(k + 1));
      }
    }
    return sum;
  }
}
