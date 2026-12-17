package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221273 T(n,k) is the number of n X k arrays of occupancy after each element moves to some king-move neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221273 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221273() {
    super(KING, 2, true);
  }
}
