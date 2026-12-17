package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153937 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 4 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153937 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153937() {
    super(5, 4, false, Symmetry.BOTH);
  }
}
