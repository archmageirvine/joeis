package irvine.oeis.a182;

import irvine.oeis.triangle.LambdaTable;

/**
 * A182222 Number T(n,k) of standard Young tableaux of n cells and height &gt;= k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A182222 extends LambdaTable {

  private A182222(final A182172 table) {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> k == 0 ? table.matrixElement(n, n)
      : table.matrixElement(n, n).subtract(table.matrixElement(n, k - 1)));
  }

  /** Construct the sequence. */
  public A182222() {
    this(new A182172());
  }
}
