package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318852 Number of rooted trees with n nodes such that no more than five isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318852 extends LambdaSequence {

  /** Construct the sequence. */
  public A318852() {
    this(new BoundedRootedTrees(5));
  }

  private A318852(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
