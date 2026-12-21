package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121634 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and having k 2-cell columns starting at level 0 (n &gt;= 1; 0 &lt;= k &lt;= n-1).
 * @author Gregory Morse
 */
public class A121634 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121634() {
    super(1, n -> new Integer[] {0, n - 1}, 1, 0, (s, j) -> j == 0 ? s + 1 : j,
      (s, k, j) -> j == 0 ? (s == 1 ? 1 : 0) : k + (j == 2 ? 1 : 0));
  }
}
