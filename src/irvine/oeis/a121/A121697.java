package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121697 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and having k columns ending at an odd level (0&lt;=k&lt;=n). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121697 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121697() {
    super(0, n -> new Integer[] {0, n}, 1, 1, (s, j) -> j == 0 ? s : s + 1,
      (s, k, j) -> j == 0 ? s - k : k + ((j & 1) == 1 ? 1 : 0));
  }
}
