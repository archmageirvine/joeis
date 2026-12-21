package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318865 Number of rooted trees with n nodes such that eight equals the maximum number of isomorphic subtrees extending from the same node.
 * @author Gregory Morse
 */
public class A318865 extends LambdaSequence {

  /** Construct the sequence. */
  public A318865() {
    this(new BoundedRootedTrees(8), new BoundedRootedTrees(7));
  }

  private A318865(final BoundedRootedTrees trees, final BoundedRootedTrees lower) {
    super(8, n -> trees.count(n).subtract(lower.count(n)));
  }
}
