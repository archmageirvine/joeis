package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153919 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 2 ones in any 5 X 5 X 5 subtriangle.
 * reflection with no more than 2 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153919 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153919() {
    super(5, 2, false, Symmetry.BOTH);
  }
}
