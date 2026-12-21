package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121637 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and having k 2-cell columns (n&gt;=1; 0&lt;=k&lt;=n-1). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121637 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121637() {
    super(1, n -> new Integer[] {0, n - 1}, 1, 0, (s, j) -> j == 0 ? s + 1 : j,
      (s, k, j) -> j == 0 ? k - (s == 2 ? 1 : 0) + (s == 1 ? 1 : 0) : k + (j == 2 ? 1 : 0));
  }
}
