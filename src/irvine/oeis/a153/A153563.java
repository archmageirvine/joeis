package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153563 Number of planar n X n X n binary triangular grids with no more than 9 ones in any similarly oriented 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153563 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153563() {
    super(4, 9, true, Symmetry.NONE);
  }
}
