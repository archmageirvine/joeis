package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221723 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221723 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221723() {
    super(SLANTED | STAY, 9, false);
  }
}
