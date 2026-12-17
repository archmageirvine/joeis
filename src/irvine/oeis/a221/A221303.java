package irvine.oeis.a221;

import irvine.oeis.array.BoundedGridOccupancies;

/**
 * A221303 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221303 extends BoundedGridOccupancies {

  /** Construct the sequence. */
  public A221303() {
    super(true, false);
  }
}
