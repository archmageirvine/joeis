package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153923 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 3 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153923 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153923() {
    super(4, 3, false, Symmetry.ROTATION);
  }
}
