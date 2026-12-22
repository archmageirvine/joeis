package irvine.oeis.a231;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A231568 Number T(n,k) of equivalence classes of ways of placing k 4 X 4 tiles in an n X 5 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=4, 0&lt;=k&lt;=floor(n/4), read by rows.
 * @author Gregory Morse
 */
public class A231568 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A231568() {
    super(4, 5);
  }
}
