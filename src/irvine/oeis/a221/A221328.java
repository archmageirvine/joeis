package irvine.oeis.a221;

import irvine.oeis.array.BoundedGridOccupancies;

/**
 * A221328 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221328 extends BoundedGridOccupancies {

  /** Construct the sequence. */
  public A221328() {
    super(false, true);
  }
}
