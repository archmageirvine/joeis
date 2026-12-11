package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153554 Number of planar n X n X n binary triangular grids with no more than 5 ones in any similarly oriented 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153554 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153554() {
    super(3, 5, true, Symmetry.NONE);
  }
}
