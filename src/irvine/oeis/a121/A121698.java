package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121698 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and having k columns ending at an even level (0&lt;=k&lt;=n-1). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121698 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121698() {
    super(1, n -> new Integer[] {0, n - 1}, 1, 0, (s, j) -> j == 0 ? s : s + 1,
      (s, k, j) -> j == 0 ? s - k : k + ((j & 1) == 0 ? 1 : 0));
  }
}
