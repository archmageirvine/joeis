package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121583 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n having k cells in the first two columns (n&gt;=1, k&gt;=1). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121583 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121583() {
    super(1, n -> new Integer[] {1, Math.max(1, 2 * n - 2)}, 1, 1, (s, j) -> j == 0 ? s + 1 : j,
      (s, k, j) -> j == 0 ? k + 1 : s + j);
  }
}
