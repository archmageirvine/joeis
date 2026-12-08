package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153896 Number of planar n X n X n binary triangular grids symmetric under 120-degree rotation with no more than 1 one in any 2 X 2 X 2 subtriangle.
 * 1 one in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153896 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153896() {
    super(2, 1, false, Symmetry.ROTATION);
  }
}
