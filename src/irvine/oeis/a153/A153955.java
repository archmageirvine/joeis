package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153955 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 7 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153955 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153955() {
    super(4, 7, false, Symmetry.BOTH);
  }
}
