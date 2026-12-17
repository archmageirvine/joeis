package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153949 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 6 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153949 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153949() {
    super(4, 6, false, Symmetry.BOTH);
  }
}
