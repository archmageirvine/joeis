package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221728 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221728 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221728() {
    super(SLANTED | STAY, 2, true);
  }
}
