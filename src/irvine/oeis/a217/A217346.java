package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A217346 T(n,k) = Number of n X k arrays of occupancy after each element moves to some horizontal or vertical neighbor but without 2-loops.
 * @author Gregory Morse
 */
public class A217346 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A217346() {
    super(true, false, false, 8);
  }
}
