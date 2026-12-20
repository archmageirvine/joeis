package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153911 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 2 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153911 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153911() {
    super(3, 2, false, Symmetry.ROTATION);
  }
}
