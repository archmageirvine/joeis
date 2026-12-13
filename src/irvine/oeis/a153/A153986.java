package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153986 Number of planar n X n X n binary triangular grids symmetric under 120 degree rotation with every one adjacent to exactly 2 other ones.
 * @author Gregory Morse
 */
public class A153986 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153986() {
    super(2, Symmetry.ROTATION);
  }
}
