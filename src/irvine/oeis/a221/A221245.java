package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221245 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221245 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221245() {
    super(SLANTED, 9, false);
  }
}
