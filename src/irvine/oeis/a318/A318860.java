package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318860 Number of rooted trees with n nodes such that three equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318860 extends LambdaSequence {

  /** Construct the sequence. */
  public A318860() {
    this(new BoundedRootedTrees(3), new BoundedRootedTrees(2));
  }

  private A318860(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(3, n -> trees.count(n).subtract(lower.count(n)));
  }
}
