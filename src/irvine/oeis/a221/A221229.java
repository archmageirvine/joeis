package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221229 T(n,k)=Number of nXk arrays of occupancy after each element moves to some king-move neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221229 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221229() {
    super(KING, 2, false);
  }
}
