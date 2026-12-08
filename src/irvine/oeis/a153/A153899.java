package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153899 Number of planar n X n X n binary triangular grids symmetric under 120-degree rotation with no more than 1 one in any 3 X 3 X 3 subtriangle.
 * 1 one in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153899 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153899() {
    super(3, 1, false, Symmetry.ROTATION);
  }
}
