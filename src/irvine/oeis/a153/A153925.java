package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153925 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 3 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153925 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153925() {
    super(4, 3, false, Symmetry.BOTH);
  }
}
