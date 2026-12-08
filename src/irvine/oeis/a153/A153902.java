package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153902 Number of planar n X n X n binary triangular grids symmetric under 120-degree rotation with no more than 1 one in any 4 X 4 X 4 subtriangle.
 * 1 one in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153902 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153902() {
    super(4, 1, false, Symmetry.ROTATION);
  }
}
