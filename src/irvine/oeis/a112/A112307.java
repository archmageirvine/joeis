package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.base.DyckPathCompletions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A112307 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n with height of second peak equal to k (n&gt;=1; 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A112307 extends LambdaTable {

  /** Construct the sequence. */
  public A112307() {
    super(1, 1, n -> new Integer[] {0, n - 1}, (n, k) -> k == 0 ? Z.ONE : DyckPathCompletions.count(k - 1, n - k - 1).multiply(k));
  }
}
