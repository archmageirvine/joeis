package irvine.oeis.a047;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A047629 Theta series of 14-dimensional lattice KAPPA14.2 with minimal norm 4.
 * @author Gregory Morse
 */
public class A047629 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A047629() {
    // Nebe and Sloane, Catalogue of Lattices: KAPPA14.2.html
    super(new long[][] {
      {4, 2, 0, 0, 0, -2, -2, -2, -2, -2, 1, -2, 0, 0},
      {2, 4, -2, -2, 0, -2, -1, -1, -2, 0, 1, -1, -1, 0},
      {0, -2, 4, 0, -2, 0, 1, 0, 0, -2, 0, 0, 1, 0},
      {0, -2, 0, 4, 0, 0, 0, -1, 1, 0, 0, 0, 1, 0},
      {0, 0, -2, 0, 4, 0, 0, 1, 1, 1, 0, 0, 0, 0},
      {-2, -2, 0, 0, 0, 4, 0, 2, 2, 1, -2, 1, -1, 0},
      {-2, -1, 1, 0, 0, 0, 4, 2, 2, 0, 0, 1, 1, 0},
      {-2, -1, 0, -1, 1, 2, 2, 4, 2, 0, -1, 1, 0, 0},
      {-2, -2, 0, 1, 1, 2, 2, 2, 4, 0, -1, 1, 0, 0},
      {-2, 0, -2, 0, 1, 1, 0, 0, 0, 4, -2, 1, -1, 0},
      {1, 1, 0, 0, 0, -2, 0, -1, -1, -2, 4, -2, 1, 0},
      {-2, -1, 0, 0, 0, 1, 1, 1, 1, 1, -2, 4, -1, 0},
      {0, -1, 1, 1, 0, -1, 1, 0, 0, -1, 1, -1, 4, -2},
      {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, 4}
    }, 2);
  }
}
