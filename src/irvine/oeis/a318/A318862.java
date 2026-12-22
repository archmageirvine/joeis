package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318862 Number of rooted trees with n nodes such that five equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318862 extends LambdaSequence {

  /** Construct the sequence. */
  public A318862() {
    this(new BoundedRootedTrees(5), new BoundedRootedTrees(4));
  }

  private A318862(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(5, n -> trees.count(n).subtract(lower.count(n)));
  }
}
