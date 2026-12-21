package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121585 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and having k 1-cell columns starting at level 0 (0&lt;=k&lt;=n). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121585 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121585() {
    super(0, n -> new Integer[] {0, n}, 1, 1, (s, j) -> j == 0 ? s + 1 : j,
      (s, k, j) -> j == 0 ? 0 : k + (j == 1 ? 1 : 0));
  }
}
