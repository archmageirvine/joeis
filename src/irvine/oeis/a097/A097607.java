package irvine.oeis.a097;

import irvine.oeis.base.DyckPathCompletions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A097607 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n and having leftmost valley at altitude k (if path has no valleys, then this altitude is considered to be 0).
 * @author Gregory Morse
 */
public class A097607 extends LambdaTable {

  /** Construct the sequence. */
  public A097607() {
    super(0, 0, n -> new Integer[] {0, Math.max(0, n - 2)}, (n, k) -> DyckPathCompletions.count(k + 1, n - k - 2).add(k == 0 ? 1 : 0));
  }
}
