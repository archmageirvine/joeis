package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318850 Number of rooted trees with n nodes such that no more than three isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318850 extends LambdaSequence {

  /** Construct the sequence. */
  public A318850() {
    this(new BoundedRootedTrees(3));
  }

  private A318850(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
