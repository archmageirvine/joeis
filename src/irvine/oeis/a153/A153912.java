package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153912 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 2 ones in any 3 X 3 X 3 subtriangle.
 * @author Gregory Morse
 */
public class A153912 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153912() {
    super(3, 2, false, Symmetry.MIRROR);
  }
}
