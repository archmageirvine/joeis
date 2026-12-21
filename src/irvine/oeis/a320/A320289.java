package irvine.oeis.a320;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Stirling;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000311;

/**
 * A320289 Number of phylogenetic trees with n labels and no singleton leaves.
 * @author Gregory Morse
 */
public class A320289 extends Sequence1 {

  private final A000311 mTrees = new A000311();
  private final List<Z> mCounts = new ArrayList<>();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // Partition the labels into nonsingleton blocks, then use the blocks as leaves.
    while (mCounts.size() <= mN / 2) {
      mCounts.add(mTrees.next());
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN / 2; ++k) {
      sum = sum.add(mCounts.get(k).multiply(Stirling.associatedSecondKind(2, mN, k)));
    }
    return sum;
  }
}
