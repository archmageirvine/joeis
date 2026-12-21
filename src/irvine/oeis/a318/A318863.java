package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318863 Number of rooted trees with n nodes such that six equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318863 extends LambdaSequence {

  /** Construct the sequence. */
  public A318863() {
    this(new BoundedRootedTrees(6), new BoundedRootedTrees(5));
  }

  private A318863(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(6, n -> trees.count(n).subtract(lower.count(n)));
  }
}
