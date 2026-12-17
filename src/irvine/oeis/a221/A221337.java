package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221337 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some king-move neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221337 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221337() {
    super(KING | STAY, 2, true);
  }
}
