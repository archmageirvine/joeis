package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153985 Number of planar n X n X n binary triangular grids with every one adjacent to exactly 1 other one.
 * @author Gregory Morse
 */
public class A153985 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153985() {
    super(1, Symmetry.NONE);
  }
}
