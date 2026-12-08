package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153910 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 2 ones in any 2 X 2 X 2 subtriangle.
 * reflection with no more than 2 ones in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153910 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153910() {
    super(2, 2, false, Symmetry.BOTH);
  }
}
