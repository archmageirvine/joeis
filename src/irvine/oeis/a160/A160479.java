package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence3;
import irvine.oeis.a128.A128060;
import irvine.oeis.a217.A217983;

/**
 * A160479 The ZL(n) sequence of the Zeta and Lambda triangles A160474 and A160487.
 * @author Gregory Morse
 */
public class A160479 extends Sequence3 {

  private final Sequence mA = new A217983().skip(1);
  private final Sequence mB = new A128060().skip(3);
  private int mN = 2;

  @Override
  public Z next() {
    return mA.next().multiply(2L * ++mN - 1).divide(mB.next());
  }
}
