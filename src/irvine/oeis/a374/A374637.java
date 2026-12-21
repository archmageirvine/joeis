package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.triangle.LambdaTable;

/**
 * A374637 Triangle read by rows where T(n,k) is the number of integer compositions of n whose leaders of weakly increasing runs sum to k.
 * @author Gregory Morse
 */
public class A374637 extends LambdaTable {

  /** Construct the sequence. */
  public A374637() {
    super(0, 0, n -> new Integer[] {0, n}, new CompositionLeaderCounts((x, y) -> x <= y, false)::count);
  }
}
