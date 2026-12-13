package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153988 Number of planar n X n X n binary triangular grids symmetric both under 120 degree rotation and reflection with every one adjacent to exactly 2 other ones.
 * @author Gregory Morse
 */
public class A153988 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153988() {
    super(2, Symmetry.BOTH);
  }
}
