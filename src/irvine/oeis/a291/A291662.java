package irvine.oeis.a291;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.PlaneTreeDegreeCounts;

/**
 * A291662 Number of ordered rooted trees with 2n non-root nodes such that the maximal outdegree equals n.
 * @author Gregory Morse
 */
public class A291662 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    return PlaneTreeDegreeCounts.exactly(2 * ++mN, mN);
  }
}
