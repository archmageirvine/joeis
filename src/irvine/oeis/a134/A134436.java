package irvine.oeis.a134;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A134436 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n with k cells in the second row (0&lt;=k&lt;=n-1; a deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column).
 * @author Gregory Morse
 */
public class A134436 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A134436() {
    super(1, n -> new Integer[] {0, n - 1}, 1, 0, (s, j) -> j == 0 ? 1 : s + 1,
      (s, k, j) -> j == 0 ? s : j == 1 ? k : k + 1);
  }
}
