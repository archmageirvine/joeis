package irvine.oeis.a238;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A238583 Number T(n,k) of equivalence classes of ways of placing k 4 X 4 tiles in an n X 9 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=4, 0&lt;=k&lt;=2*floor(n/4), read by rows.
 * @author Gregory Morse
 */
public class A238583 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A238583() {
    super(4, 9);
  }
}
