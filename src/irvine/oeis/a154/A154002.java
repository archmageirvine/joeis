package irvine.oeis.a154;

import irvine.oeis.TriangularSubtriangleLimit;

/**
 * A154002 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with no more than 13 ones in any 5 X 5 X 5 subtriangle.
 * reflection with no more than 13 ones in any 5 X 5 X 5 subtriangle.
 * @author Gregory Morse
 */
public class A154002 extends TriangularSubtriangleLimit {

  /** Construct the sequence. */
  public A154002() {
    super(5, 13, false, Symmetry.BOTH);
  }
}
