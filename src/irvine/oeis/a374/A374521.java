package irvine.oeis.a374;

import irvine.oeis.CompositionLeaderCounts;
import irvine.oeis.triangle.LambdaTable;

/**
 * A374521 Triangle read by rows where T(n,k) is the number of integer compositions of n whose leaders of anti-runs sum to k.
 * @author Gregory Morse
 */
public class A374521 extends LambdaTable {

  /** Construct the sequence. */
  public A374521() {
    super(0, 0, n -> new Integer[] {0, n}, new CompositionLeaderCounts((x, y) -> !x.equals(y), false)::count);
  }
}
