package irvine.oeis.a226;

import irvine.oeis.triangle.LambdaTable;

/**
 * A226874 Number T(n,k) of n-length words w over a k-ary alphabet {a1, a2, ..., ak} such that #(w,a1) &gt;= #(w,a2) &gt;= ... &gt;= #(w,ak) &gt;= 1, where #(w,x) counts the letters x in word w; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A226874 extends LambdaTable {

  private A226874(final A226873 table) {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> k == 0 ? table.matrixElement(n, k)
      : table.matrixElement(n, k).subtract(table.matrixElement(n, k - 1)));
  }

  /** Construct the sequence. */
  public A226874() {
    this(new A226873());
  }
}
