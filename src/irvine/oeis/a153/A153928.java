package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153928 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 3 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153928 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153928() {
    super(5, 3, false, Symmetry.BOTH);
  }
}
