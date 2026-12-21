package irvine.oeis.a322;

import irvine.oeis.PermutationCycleRank;
import irvine.oeis.triangle.LambdaTable;

/**
 * A322384 Number T(n,k) of entries in the k-th cycles of all permutations of [n] when cycles are ordered by decreasing lengths (and increasing smallest elements); triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A322384 extends LambdaTable {

  /** Construct the sequence. */
  public A322384() {
    super(1, 1, n -> new Integer[] {1, n}, new PermutationCycleRank(0, false)::entry);
  }
}
