package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221192 T(n,k)=Number of nXk arrays of occupancy after each element moves to some king-move neighbor.
 * @author Gregory Morse
 */
public class A221192 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221192() {
    super(KING, 9, false);
  }
}
