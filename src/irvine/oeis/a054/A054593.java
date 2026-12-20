package irvine.oeis.a054;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003027;

/**
 * A054593 Number of disconnected labeled digraphs with n nodes.
 * @author Sean A. Irvine
 */
public class A054593 extends Sequence1 {

  private final A003027 mConnected = new A003027();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    return Z.ONE.shiftLeft(mN * (mN - 1)).subtract(mConnected.next());
  }
}
