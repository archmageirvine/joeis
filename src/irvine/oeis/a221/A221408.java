package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221408 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221408 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221408() {
    super(ORTHOGONAL | STAY, 2, true);
  }
}
