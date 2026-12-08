package irvine.oeis.a154;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A154004 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with no more than 14 ones in any 5 X 5 X 5 subtriangle.
 * than 14 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A154004 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A154004() {
    super(5, 14, false, Symmetry.MIRROR);
  }
}
