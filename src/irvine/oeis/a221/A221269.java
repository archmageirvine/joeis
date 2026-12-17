package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221269 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some king-move neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221269 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221269() {
    super(KING | STAY, 2, false);
  }
}
