package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153908 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 2 ones in any 2 X 2 X 2 subtriangle.
 * 2 ones in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153908 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153908() {
    super(2, 2, false, Symmetry.ROTATION);
  }
}
