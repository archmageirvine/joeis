package irvine.oeis.a338;

import irvine.math.graph.RegularCycleCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A338279 Number of 3-uniform 2-regular hypergraphs on 3n unlabeled nodes.
 * @author Gregory Morse
 */
public class A338279 extends Sequence1 {

  private final RegularCycleCounts mCounts = new RegularCycleCounts(false);
  private int mN = 0;
  private Z mPrev = Z.ONE;

  @Override
  public Z next() {
    // Dualize and exclude multigraphs containing a triple-edge component.
    final Z t = mCounts.count(2 * ++mN, 3);
    final Z res = t.subtract(mPrev);
    mPrev = t;
    return res;
  }
}
