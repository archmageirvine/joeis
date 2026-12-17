package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221275 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221275 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221275() {
    super(SLANTED, 2, true);
  }
}
