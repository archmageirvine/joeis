package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153522 Number of planar n X n X n binary triangular grids with no more than 2 ones in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153522 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153522() {
    super(2, 2, false, Symmetry.NONE);
  }
}
