package irvine.oeis.a154;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A154005 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 14 ones in any 5 X 5 X 5 subtriangle.
 * reflection with no more than 14 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A154005 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A154005() {
    super(5, 14, false, Symmetry.BOTH);
  }
}
