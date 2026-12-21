package irvine.oeis.a231;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A231473 Number T(n,k) of equivalence classes of ways of placing k 3 X 3 tiles in an n X 5 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=3, 0&lt;=k&lt;=floor(n/3), read by rows.
 * @author Gregory Morse
 */
public class A231473 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A231473() {
    super(3, 5);
  }
}
