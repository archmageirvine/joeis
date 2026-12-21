package irvine.oeis.a350;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350015 Irregular triangle read by rows: T(n,k) is the number of n-permutations whose third-longest cycle has length exactly k; n &gt;= 0, 0 &lt;= k &lt;= floor(n/3).
 * @author Gregory Morse
 */
public class A350015 extends LambdaTable {

  /** Construct the sequence. */
  public A350015() {
    super(0, 0, n -> new Integer[] {0, n / 3}, new PermutationCycleRank(3, false)::count);
  }
}
