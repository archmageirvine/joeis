package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153549 Number of planar n X n X n binary triangular grids with no more than 2 ones in any similarly oriented 2 X 2 X 2 subtriangle.
 * 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153549 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153549() {
    super(2, 2, true, Symmetry.NONE);
  }
}
