package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.LabeledBranchingHistories;

/**
 * A381486 Number of labeled histories for rooted ternary trees with 2n+1 leaves if simultaneous trifurcations are allowed.
 * @author Gregory Morse
 */
public class A381486 extends Sequence0 {
  private final LabeledBranchingHistories mHistories = new LabeledBranchingHistories(false);
  private int mN = -1;

  @Override
  public Z next() {
    return mHistories.count(2 * ++mN + 1);
  }
}
