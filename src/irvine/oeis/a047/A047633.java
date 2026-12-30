package irvine.oeis.a047;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A047633 Theta series of 14-dimensional lattice C2 X S7 with minimal norm 4.
 * @author Gregory Morse
 */
public class A047633 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A047633() {
    // Nebe and Sloane, Catalogue of Lattices: P14.4.html
    super(new long[][] {
      {4, 0, 2, 0, 0, 0, 0, -1, 0, 2, 2, 0, 2, 1},
      {0, 4, 1, 0, -2, 2, 0, 2, 0, -1, 0, 0, 0, 0},
      {2, 1, 4, 0, 0, 1, -1, 1, -1, 1, 1, 0, 1, 1},
      {0, 0, 0, 4, 0, 0, -1, -1, 1, 0, 0, 0, 0, 0},
      {0, -2, 0, 0, 4, -1, 0, -1, -1, 0, 0, 1, 1, -1},
      {0, 2, 1, 0, -1, 4, 1, 1, 0, 1, 0, 1, 0, 0},
      {0, 0, -1, -1, 0, 1, 4, 0, 1, 1, 0, 0, -1, -1},
      {-1, 2, 1, -1, -1, 1, 0, 4, 0, 0, 0, 0, 0, 0},
      {0, 0, -1, 1, -1, 0, 1, 0, 4, 0, -1, 0, 0, 2},
      {2, -1, 1, 0, 0, 1, 1, 0, 0, 4, 1, 0, 2, 1},
      {2, 0, 1, 0, 0, 0, 0, 0, -1, 1, 4, -1, 1, -1},
      {0, 0, 0, 0, 1, 1, 0, 0, 0, 0, -1, 4, 1, 0},
      {2, 0, 1, 0, 1, 0, -1, 0, 0, 2, 1, 1, 4, 2},
      {1, 0, 1, 0, -1, 0, -1, 0, 2, 1, -1, 0, 2, 4}
    }, 2);
  }
}
