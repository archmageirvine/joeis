package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153576 Number of planar n X n X n binary triangular grids with no more than 14 ones in any similarly oriented 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153576 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153576() {
    super(5, 14, true, Symmetry.NONE);
  }
}
