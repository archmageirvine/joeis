package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153931 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 4 ones in any 3 X 3 X 3 subtriangle.
 * reflection with no more than 4 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153931 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153931() {
    super(3, 4, false, Symmetry.BOTH);
  }
}
