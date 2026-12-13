package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153982 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with every one adjacent to exactly 1 other one.
 * @author Gregory Morse
 */
public class A153982 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153982() {
    super(1, Symmetry.ROTATION);
  }
}
