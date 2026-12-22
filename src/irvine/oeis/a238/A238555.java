package irvine.oeis.a238;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A238555 Number T(n,k) of equivalence classes of ways of placing k 2 X 2 tiles in an n X 7 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=2, 0&lt;=k&lt;=3*floor(n/2), read by rows.
 * @author Gregory Morse
 */
public class A238555 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A238555() {
    super(2, 7);
  }
}
