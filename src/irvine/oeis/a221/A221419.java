package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221419 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221419 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221419() {
    super(SKEW | STAY, 2, true);
  }
}
