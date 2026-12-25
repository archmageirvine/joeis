package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.LabeledBranchingHistories;

/**
 * A396088 Number of labeled histories for rooted at-most-trifurcating trees with n leaves, if simultaneous branching events are allowed.
 * @author Gregory Morse
 */
public class A396088 extends Sequence1 {
  private final LabeledBranchingHistories mHistories = new LabeledBranchingHistories(true);
  private int mN = 0;

  @Override
  public Z next() {
    return mHistories.count(++mN);
  }
}
