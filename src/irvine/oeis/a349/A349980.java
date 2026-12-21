package irvine.oeis.a349;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A349980 Irregular triangle read by rows: T(n,k) is the number of n-permutations whose second-shortest cycle has length exactly k; n &gt;= 0, 0 &lt;= k &lt;= max(0,n-1).
 * @author Gregory Morse
 */
public class A349980 extends LambdaTable {

  /** Construct the sequence. */
  public A349980() {
    super(0, 0, n -> new Integer[] {0, Math.max(0, n - 1)}, new PermutationCycleRank(2, true)::count);
  }
}
