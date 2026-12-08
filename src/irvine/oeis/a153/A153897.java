package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153897 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 1 one in any 2 X 2 X 2 subtriangle.
 * than 1 one in any 2 X 2 X 2 subtriangle.
 * @author Gregory Morse
 */
public class A153897 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153897() {
    super(2, 1, false, Symmetry.MIRROR);
  }
}
