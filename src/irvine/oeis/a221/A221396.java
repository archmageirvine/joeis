package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221396 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221396 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221396() {
    super(TRIANGULAR | STAY, 2, true);
  }
}
