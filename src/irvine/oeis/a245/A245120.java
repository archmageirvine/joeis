package irvine.oeis.a245;

import irvine.oeis.MonotoneLimbTrees;
import irvine.oeis.triangle.LambdaTable;

/**
 * A245120 Number T(n,k) of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) k; triangle T(n,k), n&gt;=1, 0&lt;=k&lt;=max-index-of-row(n), read by rows.
 * @author Gregory Morse
 */
public class A245120 extends LambdaTable {

  /** Construct the sequence. */
  public A245120() {
    this(new MonotoneLimbTrees(false, true));
  }

  private A245120(final MonotoneLimbTrees counts) {
    super(1, 1, n -> new Integer[] {0, counts.lastDegree(n)}, counts::count);
  }
}
