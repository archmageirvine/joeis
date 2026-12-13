package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153984 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with every one adjacent to exactly 1 other one.
 * @author Gregory Morse
 */
public class A153984 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153984() {
    super(1, Symmetry.BOTH);
  }
}
