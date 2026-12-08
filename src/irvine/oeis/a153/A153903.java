package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153903 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 1 one in any 4 X 4 X 4 subtriangle.
 * than 1 one in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153903 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153903() {
    super(4, 1, false, Symmetry.MIRROR);
  }
}
