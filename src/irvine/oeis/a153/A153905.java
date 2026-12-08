package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153905 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 1 one in any 5 X 5 X 5 subtriangle.
 * 1 one in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153905 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153905() {
    super(5, 1, false, Symmetry.ROTATION);
  }
}
