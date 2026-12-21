package irvine.oeis.a350;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350273 Irregular triangle read by rows: T(n,k) is the number of n-permutations whose fourth-longest cycle has length exactly k; n &gt;= 0, 0 &lt;= k &lt;= floor(n/4).
 * @author Gregory Morse
 */
public class A350273 extends LambdaTable {

  /** Construct the sequence. */
  public A350273() {
    super(0, 0, n -> new Integer[] {0, n / 4}, new PermutationCycleRank(4, false)::count);
  }
}
