package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318857 Number of rooted trees with n nodes such that no more than ten isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318857 extends LambdaSequence {

  /** Construct the sequence. */
  public A318857() {
    this(new BoundedRootedTrees(10));
  }

  private A318857(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
