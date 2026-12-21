package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318867 Number of rooted trees with n nodes such that ten equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318867 extends LambdaSequence {

  /** Construct the sequence. */
  public A318867() {
    this(new BoundedRootedTrees(10), new BoundedRootedTrees(9));
  }

  private A318867(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(10, n -> trees.count(n).subtract(lower.count(n)));
  }
}
