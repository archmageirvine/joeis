package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318854 Number of rooted trees with n nodes such that no more than seven isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318854 extends LambdaSequence {

  /** Construct the sequence. */
  public A318854() {
    this(new BoundedRootedTrees(7));
  }

  private A318854(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
