package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318856 Number of rooted trees with n nodes such that no more than nine isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318856 extends LambdaSequence {

  /** Construct the sequence. */
  public A318856() {
    this(new BoundedRootedTrees(9));
  }

  private A318856(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
