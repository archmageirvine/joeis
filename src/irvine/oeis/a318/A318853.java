package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318853 Number of rooted trees with n nodes such that no more than six isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318853 extends LambdaSequence {

  /** Construct the sequence. */
  public A318853() {
    this(new BoundedRootedTrees(6));
  }

  private A318853(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
