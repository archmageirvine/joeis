package irvine.oeis.a100;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A100822 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n with k cells in the first column. (A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column).
 * @author Gregory Morse
 */
public class A100822 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A100822() {
    super(1, n -> new Integer[] {1, n}, 0, 1, (s, j) -> 0,
      (s, k, j) -> j == 0 ? k + 1 : j);
  }
}
