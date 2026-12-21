package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121552 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and area k (n&gt;=1, k&gt;=1). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121552 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121552() {
    super(1, n -> new Integer[] {1, n * (n - 1) / 2 + 1}, 0, 1, (s, j) -> 0,
      (s, k, j) -> k + Math.max(1, j));
  }
}
