package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153898 Number of planar n X n X n binary triangular grids symmetric both under 120-degree rotation and reflection with no more than 1 one in any 2 X 2 X 2 subtriangle.
 * reflection with no more than 1 one in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153898 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153898() {
    super(2, 1, false, Symmetry.BOTH);
  }
}
