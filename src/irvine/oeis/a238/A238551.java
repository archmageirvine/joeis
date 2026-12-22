package irvine.oeis.a238;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A238551 Number T(n,k) of equivalence classes of ways of placing k 3 X 3 tiles in an n X 6 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=3, 0&lt;=k&lt;=2*floor(n/3), read by rows.
 * @author Gregory Morse
 */
public class A238551 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A238551() {
    super(3, 6);
  }
}
