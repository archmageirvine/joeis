package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153987 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with every one adjacent to exactly 2 other ones.
 * @author Gregory Morse
 */
public class A153987 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153987() {
    super(2, Symmetry.MIRROR);
  }
}
