package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121748 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and having k columns of even length (0 &lt;= k &lt; n). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121748 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121748() {
    super(1, n -> new Integer[] {0, n - 1}, 1, 0, (s, j) -> j == 0 ? s + 1 : j,
      (s, k, j) -> j == 0 ? k + ((s & 1) == 1 ? 1 : -1) : k + ((j & 1) == 0 ? 1 : 0));
  }
}
