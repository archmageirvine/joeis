package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221308 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221308 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221308() {
    super(TRIANGULAR, 2, true);
  }
}
