package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153938 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 5 ones in any 3 X 3 X 3 subtriangle.
 * 5 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153938 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153938() {
    super(3, 5, false, Symmetry.ROTATION);
  }
}
