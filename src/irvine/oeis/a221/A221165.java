package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221165 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221165 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221165() {
    super(TRIANGULAR | STAY, 9, false);
  }
}
