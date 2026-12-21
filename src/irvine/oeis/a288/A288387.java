package irvine.oeis.a288;

import irvine.oeis.triangle.LambdaTable;

/**
 * A288387 Number T(n,k) of Dyck paths of semilength n such that the minimum number of peaks over all positive levels equals k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A288387 extends LambdaTable {

  private A288387(final A288386 table) {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> table.a(n, k).subtract(table.a(n, k + 1)));
  }

  /** Construct the sequence. */
  public A288387() {
    this(new A288386());
  }
}
