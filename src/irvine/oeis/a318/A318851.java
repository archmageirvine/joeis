package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318851 Number of rooted trees with n nodes such that no more than four isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318851 extends LambdaSequence {

  /** Construct the sequence. */
  public A318851() {
    this(new BoundedRootedTrees(4));
  }

  private A318851(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
