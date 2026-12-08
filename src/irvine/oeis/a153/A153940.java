package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153940 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 5 ones in any 3 X 3 X 3 subtriangle.
 * reflection with no more than 5 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153940 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153940() {
    super(3, 5, false, Symmetry.BOTH);
  }
}
