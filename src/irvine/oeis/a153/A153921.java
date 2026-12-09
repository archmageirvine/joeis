package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153921 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 3 ones in any 3 X 3 X 3 subtriangle.
 * than 3 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153921 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153921() {
    super(3, 3, false, Symmetry.MIRROR);
  }
}
