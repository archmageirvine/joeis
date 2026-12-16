package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a326.A326704;

/**
 * A329626 Smallest BII-number of an antichain with n edges.
 * @author Gregory Morse
 */
public class A329626 extends Sequence0 {

  private final A326704 mSystems = new A326704();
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
