package irvine.oeis.a047;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A047631 Theta series of 14-dimensional lattice (SU(3,3) x C4).C2 with minimal norm 3.
 * @author Gregory Morse
 */
public class A047631 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A047631() {
    // Nebe and Sloane, Catalogue of Lattices: P14.2.html
    super(new long[][] {
      {3, -1, 1, 1, 0, 0, -1, 0, 0, -1, 0, 1, -1, -1},
      {-1, 3, 1, 0, 1, 1, 0, -1, 1, 0, -1, -1, 1, 0},
      {1, 1, 3, 1, 0, 0, -1, 0, 0, 0, -1, 0, 0, 0},
      {1, 0, 1, 3, -1, -1, 0, 0, 0, 0, 0, 1, -1, 0},
      {0, 1, 0, -1, 3, 1, 0, 0, 0, -1, 0, 0, 1, 0},
      {0, 1, 0, -1, 1, 3, 0, 0, 0, 0, -1, -1, 0, -1},
      {-1, 0, -1, 0, 0, 0, 3, -1, 1, 1, 0, 0, 1, 0},
      {0, -1, 0, 0, 0, 0, -1, 3, -1, 1, 1, 0, 0, 1},
      {0, 1, 0, 0, 0, 0, 1, -1, 3, 0, 0, 1, 1, 0},
      {-1, 0, 0, 0, -1, 0, 1, 1, 0, 3, 1, -1, 1, 0},
      {0, -1, -1, 0, 0, -1, 0, 1, 0, 1, 3, 1, 1, 0},
      {1, -1, 0, 1, 0, -1, 0, 0, 1, -1, 1, 3, 0, 1},
      {-1, 1, 0, -1, 1, 0, 1, 0, 1, 1, 1, 0, 3, 1},
      {-1, 0, 0, 0, 0, -1, 0, 1, 0, 0, 0, 1, 1, 3}
    }, 1);
  }
}
