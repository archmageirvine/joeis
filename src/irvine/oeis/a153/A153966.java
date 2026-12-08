package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153966 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 9 ones in any 4 X 4 X 4 subtriangle.
 * than 9 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153966 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153966() {
    super(4, 9, false, Symmetry.MIRROR);
  }
}
