package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153916 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 2 ones in any 4 X 4 X 4 subtriangle.
 * reflection with no more than 2 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153916 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153916() {
    super(4, 2, false, Symmetry.BOTH);
  }
}
