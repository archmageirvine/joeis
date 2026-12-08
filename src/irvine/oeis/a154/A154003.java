package irvine.oeis.a154;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A154003 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with no more than 14 ones in any 5 X 5 X 5 subtriangle.
 * 14 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A154003 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A154003() {
    super(5, 14, false, Symmetry.ROTATION);
  }
}
