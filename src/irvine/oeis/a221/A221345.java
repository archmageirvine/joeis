package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221345 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221345 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221345() {
    super(SLANTED | STAY, 2, false);
  }
}
