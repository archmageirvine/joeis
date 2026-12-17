package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A221240 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221240 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A221240() {
    super(true, false, true, 8);
  }
}
