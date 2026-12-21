package irvine.oeis.a101;

import irvine.oeis.triangle.LambdaTable;

/**
 * A101974 Triangle read by rows: number of Dyck paths of semilength n with k peaks before the first return (1&lt;= k &lt;n).
 * @author Gregory Morse
 */
public class A101974 extends LambdaTable {

  private A101974(final A101975 after) {
    super(1, 1, n -> new Integer[] {1, Math.max(1, n - 1)},
      (n, k) -> k == 1 ? after.a(n, 0).add(after.a(n, 1)) : after.a(n, k));
  }

  /** Construct the sequence. */
  public A101974() {
    this(new A101975());
  }
}
