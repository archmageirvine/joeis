package irvine.oeis.a349;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A349979 Irregular triangle read by rows: T(n,k) is the number of n-permutations whose second-longest cycle has length exactly k; n&gt;=0, 0&lt;=k&lt;=floor(n/2).
 * @author Gregory Morse
 */
public class A349979 extends LambdaTable {

  /** Construct the sequence. */
  public A349979() {
    super(0, 0, n -> new Integer[] {0, n / 2}, new PermutationCycleRank(2, false)::count);
  }
}
