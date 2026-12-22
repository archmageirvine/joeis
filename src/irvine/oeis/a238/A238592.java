package irvine.oeis.a238;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A238592 Number T(n,k) of equivalence classes of ways of placing k 3 X 3 tiles in an n X 10 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=3, 0&lt;=k&lt;=3*floor(n/3), read by rows.
 * @author Gregory Morse
 */
public class A238592 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A238592() {
    super(3, 10);
  }
}
