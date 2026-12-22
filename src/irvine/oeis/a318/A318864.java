package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318864 Number of rooted trees with n nodes such that seven equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318864 extends LambdaSequence {

  /** Construct the sequence. */
  public A318864() {
    this(new BoundedRootedTrees(7), new BoundedRootedTrees(6));
  }

  private A318864(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(7, n -> trees.count(n).subtract(lower.count(n)));
  }
}
