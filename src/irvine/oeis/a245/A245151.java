package irvine.oeis.a245;

import irvine.oeis.ThickeningLimbTrees;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A245151 Number T(n,k) of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) k; triangle T(n,k), n&gt;=1, 0&lt;=k&lt;=n-1, read by rows.
 * @author Gregory Morse
 */
public class A245151 extends LambdaTriangle {

  /** Construct the sequence. */
  public A245151() {
    super(1, 1, 0, new ThickeningLimbTrees()::count);
  }
}
