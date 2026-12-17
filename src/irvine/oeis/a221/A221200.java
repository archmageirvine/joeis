package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221200 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221200 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221200() {
    super(SLANTED, 2, false);
  }
}
