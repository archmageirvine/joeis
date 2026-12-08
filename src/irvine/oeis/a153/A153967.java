package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153967 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 9 ones in any 4 X 4 X 4 subtriangle.
 * reflection with no more than 9 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153967 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153967() {
    super(4, 9, false, Symmetry.BOTH);
  }
}
