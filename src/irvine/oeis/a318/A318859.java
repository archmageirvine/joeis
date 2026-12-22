package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318859 Number of rooted trees with n nodes such that two equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318859 extends LambdaSequence {

  /** Construct the sequence. */
  public A318859() {
    this(new BoundedRootedTrees(2), new BoundedRootedTrees(1));
  }

  private A318859(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(2, n -> trees.count(n).subtract(lower.count(n)));
  }
}
