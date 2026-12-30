package irvine.oeis.a047;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A047635 Theta series of 14-dimensional lattice M14,2 with minimal norm 7.
 * @author Gregory Morse
 */
public class A047635 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A047635() {
    // Nebe and Sloane, Catalogue of Lattices: P14.6.html
    super(new long[][] {
      {7, 2, -1, 1, 3, 1, 1, 1, 1, 3, 2, 1, 0, 2},
      {2, 7, 1, -1, 3, 3, 1, 1, 1, -2, 0, -1, 3, 3},
      {-1, 1, 7, 3, -1, 1, 1, 2, -3, 1, 1, -2, 2, -1},
      {1, -1, 3, 7, -1, 1, 2, 1, -1, 1, 3, 2, 1, -2},
      {3, 3, -1, -1, 7, 1, 1, 1, 0, -1, -2, 1, 2, 1},
      {1, 3, 1, 1, 1, 7, -1, 2, 3, -1, -1, 1, 3, -1},
      {1, 1, 1, 2, 1, -1, 7, 1, -1, 2, 1, -1, -1, 0},
      {1, 1, 2, 1, 1, 2, 1, 7, 0, 1, -1, -2, 3, 1},
      {1, 1, -3, -1, 0, 3, -1, 0, 7, 1, -1, 2, -1, 1},
      {3, -2, 1, 1, -1, -1, 2, 1, 1, 7, 3, 1, -1, 2},
      {2, 0, 1, 3, -2, -1, 1, -1, -1, 3, 7, 1, 1, 2},
      {1, -1, -2, 2, 1, 1, -1, -2, 2, 1, 1, 7, 0, 1},
      {0, 3, 2, 1, 2, 3, -1, 3, -1, -1, 1, 0, 7, 1},
      {2, 3, -1, -2, 1, -1, 0, 1, 1, 2, 2, 1, 1, 7}
    }, 1);
  }
}
