package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BoundedRootedTrees;

/**
 * A318855 Number of rooted trees with n nodes such that no more than eight isomorphic subtrees extend from the same node.
 * @author Gregory Morse
 */
public class A318855 extends LambdaSequence {

  /** Construct the sequence. */
  public A318855() {
    this(new BoundedRootedTrees(8));
  }

  private A318855(final BoundedRootedTrees trees) {
    super(0, trees::count);
  }
}
