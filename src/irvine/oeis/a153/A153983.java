package irvine.oeis.a153;

import irvine.oeis.TriangularGridDegree;

/**
 * A153983 Number of planar n X n X n binary triangular grids with mirror symmetry about one altitude with every one adjacent to exactly 1 other one.
 * @author Gregory Morse
 */
public class A153983 extends TriangularGridDegree {

  /** Construct the sequence. */
  public A153983() {
    super(1, Symmetry.MIRROR);
  }
}
