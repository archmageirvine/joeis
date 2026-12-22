package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318861 Number of rooted trees with n nodes such that four equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318861 extends LambdaSequence {

  /** Construct the sequence. */
  public A318861() {
    this(new BoundedRootedTrees(4), new BoundedRootedTrees(3));
  }

  private A318861(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(4, n -> trees.count(n).subtract(lower.count(n)));
  }
}
