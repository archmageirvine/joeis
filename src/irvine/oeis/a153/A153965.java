package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153965 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 9 ones in any 4 X 4 X 4 subtriangle.
 * 9 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153965 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153965() {
    super(4, 9, false, Symmetry.ROTATION);
  }
}
