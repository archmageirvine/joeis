package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221225 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some king-move neighbor.
 * @author Gregory Morse
 */
public class A221225 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221225() {
    super(KING | STAY, 9, false);
  }
}
