package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.triangle.LambdaTable;

/**
 * A227774 Triangular array read by rows: T(n,k) is the number of rooted identity trees with n nodes having exactly k subtrees from the root.
 * @author Gregory Morse
 */
public class A227774 extends LambdaTable {

  /** Construct the sequence. */
  public A227774() {
    this(new IdentityTreeRootDegrees());
  }

  private A227774(final IdentityTreeRootDegrees trees) {
    super(1, 1, n -> new Integer[] {n == 1 ? 0 : 1, trees.lastDegree(n)}, trees::count);
  }
}
