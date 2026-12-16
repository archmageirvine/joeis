package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329628 Smallest BII-number of an intersecting antichain with n edges.
 * @author Gregory Morse
 */
public class A329628 extends Sequence0 {

  private final A329561 mSystems = new A329561();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z code;
    do {
      code = mSystems.next();
    } while (code.bitCount() != mN);
    return code;
  }
}
