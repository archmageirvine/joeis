package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153913 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 2 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153913 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153913() {
    super(3, 2, false, Symmetry.BOTH);
  }
}
