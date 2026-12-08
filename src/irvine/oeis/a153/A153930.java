package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153930 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 4 ones in any 3 X 3 X 3 subtriangle.
 * than 4 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153930 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153930() {
    super(3, 4, false, Symmetry.MIRROR);
  }
}
