package irvine.oeis.a244;

import irvine.oeis.MonotoneLimbTrees;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A244657 Number T(n,k) of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) k; triangle T(n,k), n&gt;=1, 0&lt;=k&lt;=n-1, read by rows.
 * @author Gregory Morse
 */
public class A244657 extends LambdaTriangle {

  /** Construct the sequence. */
  public A244657() {
    super(1, 1, 0, new MonotoneLimbTrees(false, false)::count);
  }
}
