package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221001 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A221001 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221001() {
    super(ORTHOGONAL | STAY, 9, false);
  }
}
