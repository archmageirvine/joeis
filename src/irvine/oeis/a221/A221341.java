package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A221341 T(n,k)=Number of nXk arrays of occupancy after each element moves to some king-move neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221341 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A221341() {
    super(true, true, true, 2);
  }
}
