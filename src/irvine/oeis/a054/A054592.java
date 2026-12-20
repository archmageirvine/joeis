package irvine.oeis.a054;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001187;

/**
 * A054592 Number of disconnected labeled graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A054592 extends Sequence0 {

  private final A001187 mGraphs = new A001187();

  private long mN = -1;

  @Override
  public Z next() {
    return Z.ONE.shiftLeft(++mN * (mN - 1) / 2).subtract(mGraphs.next());
  }
}
