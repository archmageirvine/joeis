package irvine.oeis.a350;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350016 Irregular triangle read by rows: T(n,k) is the number of n-permutations whose third-shortest cycle has length exactly k; n &gt;= 0, 0 &lt;= k &lt;= max(0,n-2).
 * @author Gregory Morse
 */
public class A350016 extends LambdaTable {

  /** Construct the sequence. */
  public A350016() {
    super(0, 0, n -> new Integer[] {0, Math.max(0, n - 2)}, new PermutationCycleRank(3, true)::count);
  }
}
