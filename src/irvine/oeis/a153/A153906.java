package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153906 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 1 one in any 5 X 5 X 5 subtriangle.
 * than 1 one in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A153906 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153906() {
    super(5, 1, false, Symmetry.MIRROR);
  }
}
