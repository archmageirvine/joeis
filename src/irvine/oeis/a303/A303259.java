package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.PlaneTreeDegreeCounts;

/**
 * A303259 Number of ordered rooted trees with n non-root nodes such that the maximal outdegree equals ceiling(n/2).
 * @author Gregory Morse
 */
public class A303259 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    return PlaneTreeDegreeCounts.exactly(++mN, (mN + 1) / 2);
  }
}
