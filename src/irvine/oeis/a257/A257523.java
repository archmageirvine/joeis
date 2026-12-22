package irvine.oeis.a257;

import irvine.oeis.triangle.RectangleTilePackingTriangle;

/**
 * A257523 Number T(n,k) of equivalence classes of ways of placing k 4 X 4 tiles in an n X 7 rectangle under all symmetry operations of the rectangle; irregular triangle T(n,k), n&gt;=4, 0&lt;=k&lt;=floor(n/4), read by rows.
 * @author Gregory Morse
 */
public class A257523 extends RectangleTilePackingTriangle {

  /** Construct the sequence. */
  public A257523() {
    super(4, 7);
  }
}
