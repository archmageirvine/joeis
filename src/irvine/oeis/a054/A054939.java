package irvine.oeis.a054;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000142;
import irvine.oeis.a001.A001187;

/**
 * A054939 Number of connected labeled graphs with n nodes and an even number of edges.
 * @author Sean A. Irvine
 */
public class A054939 extends Sequence1 {

  private final A001187 mGraphs = new A001187();

  private final Sequence mF = new A000142();
  private boolean mEven = false;
  {
    mGraphs.next();
  }

  @Override
  public Z next() {
    mEven = !mEven;
    return mGraphs.next().signedAdd(mEven, mF.next()).divide2();
  }
}
