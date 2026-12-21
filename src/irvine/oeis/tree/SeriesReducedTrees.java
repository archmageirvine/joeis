package irvine.oeis.tree;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * Unlabeled rooted trees formed from leaves or a multiset of at least two subtrees.
 * @author Gregory Morse
 */
public abstract class SeriesReducedTrees extends EulerTransform {

  /** Construct the sequence. */
  protected SeriesReducedTrees() {
    super(1);
  }

  @Override
  protected abstract Z advance();

  @Override
  public Z next() {
    // With only leaves as the input at n, the transform adds precisely the
    // nonsingleton multisets. Include these new trees as inputs for later terms.
    final Z trees = super.next();
    final Z extra = trees.subtract(mAs.get(mN));
    mAs.set(mN, trees);
    mCs.set(mN, mCs.get(mN).add(extra.multiply(mN)));
    mBs.set(mN, trees.add(extra));
    return trees;
  }
}
