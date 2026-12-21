package irvine.oeis.a121;

import irvine.oeis.triangle.DecoPolyominoTriangle;

/**
 * A121579 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n having along the lower contour exactly k reentrant corners, i.e., a vertical step that is followed by a horizontal step (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A121579 extends DecoPolyominoTriangle {

  /** Construct the sequence. */
  public A121579() {
    super(1, n -> new Integer[] {0, (n - 1) / 2}, 0, 0, (s, j) -> j == 0 ? 0 : 1,
      (s, k, j) -> j == 0 ? k + s : k);
  }
}
