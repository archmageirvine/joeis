package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002110;

/**
 * A102476 Least modulus with 2^n square roots of 1.
 * @author Gregory Morse
 */
public class A102476 extends Sequence0 {

  private final Sequence mPrimorial = new A002110().skip(1);
  private int mN = -1;

  @Override
  public Z next() {
    switch (++mN) {
      case 0:
        return Z.ONE;
      case 1:
        return Z.THREE;
      default:
        return mPrimorial.next().shiftLeft(2);
    }
  }
}
