package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221125 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221125 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221125() {
    super(SKEW | STAY, 9, false);
  }
}
