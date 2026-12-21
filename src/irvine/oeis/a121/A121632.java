package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121632 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n such that the bottom of the last column is at level k (n&gt;=1; k&gt;=0). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121632 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121632() {
    super(1, n -> new Integer[] {0, Math.max(0, n - 2)}, 0, 0, (s, j) -> j == 0 ? s : 1,
      (s, k, j) -> j == 0 ? k + s : k);
  }
}
