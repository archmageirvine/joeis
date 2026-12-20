package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A153924 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 3 ones in any 4 X 4 X 4 subtriangle.
 * @author Gregory Morse
 */
public class A153924 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A153924() {
    super(4, 3, false, Symmetry.MIRROR);
  }
}
