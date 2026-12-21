package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318866 Number of rooted trees with n nodes such that nine equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318866 extends LambdaSequence {

  /** Construct the sequence. */
  public A318866() {
    this(new BoundedRootedTrees(9), new BoundedRootedTrees(8));
  }

  private A318866(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(9, n -> trees.count(n).subtract(lower.count(n)));
  }
}
