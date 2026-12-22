package irvine.oeis.a232;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A232440 Number T(n,k) of equivalence classes of ways of placing k 5 X 5 tiles in an n X 5 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=5, 0&lt;=k&lt;=floor(n/5), read by rows.
 * @author Gregory Morse
 */
public class A232440 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A232440() {
    super(5, 5);
  }
}
