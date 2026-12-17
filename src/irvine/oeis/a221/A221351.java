package irvine.oeis.a221;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A221351 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without 2-loops.
 * @author Gregory Morse
 */
public class A221351 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A221351() {
    super(false, true, true, 8);
  }
}
