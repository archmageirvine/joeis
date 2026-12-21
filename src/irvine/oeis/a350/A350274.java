package irvine.oeis.a350;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350274 Triangle read by rows: T(n,k) is the number of n-permutations whose fourth-shortest cycle has length exactly k; n &gt;= 0, 0 &lt;= k &lt;= max(0,n-3).
 * @author Gregory Morse
 */
public class A350274 extends LambdaTable {

  /** Construct the sequence. */
  public A350274() {
    super(0, 0, n -> new Integer[] {0, Math.max(0, n - 3)}, new PermutationCycleRank(4, true)::count);
  }
}
