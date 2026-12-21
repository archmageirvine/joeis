package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.triangle.LambdaTable;

/**
 * A374748 Triangle read by rows where T(n,k) is the number of integer compositions of n whose leaders of weakly decreasing runs sum to k.
 * @author Gregory Morse
 */
public class A374748 extends LambdaTable {

  /** Construct the sequence. */
  public A374748() {
    super(0, 0, n -> new Integer[] {0, n}, new CompositionLeaderCounts((x, y) -> x >= y, false)::count);
  }
}
