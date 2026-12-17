package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A221114 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221114 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A221114() {
    super(false, false, true, 8);
  }
}
