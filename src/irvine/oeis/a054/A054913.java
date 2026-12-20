package irvine.oeis.a054;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001187;
import irvine.oeis.a006.A006125;

/**
 * A054913 Number of labeled connected graphs with n nodes such that complement is also connected.
 * @author Sean A. Irvine
 */
public class A054913 extends Sequence1 {

  private final A001187 mGraphs = new A001187();

  private final Sequence mA = new A006125();
  {
    next();
  }

  @Override
  public Z next() {
    return mGraphs.next().multiply2().subtract(mA.next());
  }
}
