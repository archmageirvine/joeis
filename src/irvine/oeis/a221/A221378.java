package irvine.oeis.a221;

import irvine.oeis.array.BoundedGridOccupancies;

/**
 * A221378 T(n,k)=Number of n X k arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221378 extends BoundedGridOccupancies {

  /** Construct the sequence. */
  public A221378() {
    super(true, true);
  }
}
