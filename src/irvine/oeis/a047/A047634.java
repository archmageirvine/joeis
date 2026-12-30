package irvine.oeis.a047;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A047634 Theta series of 14-dimensional lattice C2 X S8 with minimal norm 4.
 * @author Gregory Morse
 */
public class A047634 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A047634() {
    // Nebe and Sloane, Catalogue of Lattices: P14.5.html
    super(new long[][] {
      {4, -1, 2, 1, 0, 0, -1, -1, 0, 1, 1, 0, 0, -1},
      {-1, 4, -2, 0, 0, 0, 0, 0, 1, 1, -1, 0, 0, 0},
      {2, -2, 4, 0, 0, 1, -1, 0, 0, 0, 1, 1, -1, -1},
      {1, 0, 0, 4, 0, 1, 2, 0, -1, 1, 2, 0, -1, 1},
      {0, 0, 0, 0, 4, -1, 0, 2, 0, 1, 1, 1, 0, 1},
      {0, 0, 1, 1, -1, 4, 1, 0, -1, 1, 1, 1, -1, 0},
      {-1, 0, -1, 2, 0, 1, 4, 0, 1, 1, 1, -1, 1, 2},
      {-1, 0, 0, 0, 2, 0, 0, 4, 1, 2, 1, 1, -1, 0},
      {0, 1, 0, -1, 0, -1, 1, 1, 4, 2, 0, -1, 2, 0},
      {1, 1, 0, 1, 1, 1, 1, 2, 2, 4, 2, 0, 1, 1},
      {1, -1, 1, 2, 1, 1, 1, 1, 0, 2, 4, 1, 1, 2},
      {0, 0, 1, 0, 1, 1, -1, 1, -1, 0, 1, 4, -1, 1},
      {0, 0, -1, -1, 0, -1, 1, -1, 2, 1, 1, -1, 4, 2},
      {-1, 0, -1, 1, 1, 0, 2, 0, 0, 1, 2, 1, 2, 4}
    }, 2);
  }
}
