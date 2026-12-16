package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a326.A326749;

/**
 * A329625 Smallest BII-number of a connected set-system with n edges.
 * @author Gregory Morse
 */
public class A329625 extends Sequence0 {

  private final A326749 mSystems = new A326749();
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
