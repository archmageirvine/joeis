package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153907 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 1 one in any 5 X 5 X 5 subtriangle.
 * reflection with no more than 1 one in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153907 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153907() {
    super(5, 1, false, Symmetry.BOTH);
  }
}
