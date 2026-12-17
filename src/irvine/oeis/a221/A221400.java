package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A221400 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221400 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A221400() {
    super(false, true, true, 2);
  }
}
