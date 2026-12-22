package irvine.oeis.a318;

import irvine.oeis.tree.BoundedRootedTrees;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A318758 Number T(n,k) of rooted trees with n nodes such that k equals the maximum number of isomorphic subtrees extending from the same node; triangle T(n,k), n&gt;=1, 0&lt;=k&lt;=n-1, read by rows.
 * @author Gregory Morse
 */
public class A318758 extends LambdaTriangle {

  /** Construct the sequence. */
  public A318758() {
    this(new BoundedRootedTrees.Table());
  }

  private A318758(final BoundedRootedTrees.Table trees) {
    super(1, 1, 0, (n, k) -> k == 0 ? trees.count(n, 0) : trees.count(n, k).subtract(trees.count(n, k - 1)));
  }
}
