package irvine.oeis.a122;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A122104 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and such that the sum of the bottom levels of all columns is k (n&gt;=1, k&gt;=0; informally, the number of the "missing" cells in the right bottom corner of the polyomino). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A122104 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A122104() {
    super(1, n -> new Integer[] {0, (n - 1) * (n - 1) / 4}, 1, 0, (s, j) -> j == 0 ? s : s + 1,
      (s, k, j) -> j == 0 ? k + s - 1 : k);
  }
}
