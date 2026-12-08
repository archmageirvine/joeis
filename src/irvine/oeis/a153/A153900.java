package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153900 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 1 one in any 3 X 3 X 3 subtriangle.
 * than 1 one in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153900 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153900() {
    super(3, 1, false, Symmetry.MIRROR);
  }
}
