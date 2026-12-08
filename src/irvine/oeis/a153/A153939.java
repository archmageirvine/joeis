package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153939 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 5 ones in any 3 X 3 X 3 subtriangle.
 * than 5 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153939 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153939() {
    super(3, 5, false, Symmetry.MIRROR);
  }
}
