package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153909 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 2 ones in any 2 X 2 X 2 subtriangle.
 * than 2 ones in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153909 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153909() {
    super(2, 2, false, Symmetry.MIRROR);
  }
}
