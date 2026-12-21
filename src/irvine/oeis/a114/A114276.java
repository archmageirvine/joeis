package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.base.DyckPathCompletions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A114276 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having length of second ascent equal to k (0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A114276 extends LambdaTable {

  /** Construct the sequence. */
  public A114276() {
    super(1, 1, n -> new Integer[] {0, n - 1}, (n, k) -> k == 0 ? Z.ONE : DyckPathCompletions.count(k, n - k - 1));
  }
}
