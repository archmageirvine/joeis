package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A221106 T(n,k)=Number of nXk arrays of occupancy after each element moves to some king-move neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221106 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A221106() {
    super(true, true, true, 8);
  }
}
