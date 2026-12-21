package irvine.oeis.a320;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Stirling;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A320154 Number of series-reduced balanced rooted trees whose leaves form a set partition of {1,...,n}.
 * @author Gregory Morse
 */
public class A320154 extends Sequence1 {

  private final List<Z> mTrees = new ArrayList<>();

  /** Construct the sequence. */
  public A320154() {
    mTrees.add(Z.ZERO);
  }

  @Override
  public Z next() {
    // Contract the bottom level of a balanced tree with n labeled leaves.
    // The sibling groups form a partition without singletons.
    final int n = mTrees.size();
    Z count = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n / 2; ++k) {
      count = count.add(mTrees.get(k).multiply(Stirling.associatedSecondKind(2, n, k)));
    }
    mTrees.add(count);
    // Each leaf of a labeled tree now represents a block of labels.
    return Stirling2TransformSequence.stirling2(mTrees);
  }
}
