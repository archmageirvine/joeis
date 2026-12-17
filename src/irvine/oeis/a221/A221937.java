package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;

/**
 * A221937 T(n,k)=Number of nXk arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221937 extends TurnRestrictedOccupancies {

  /** Construct the sequence. */
  public A221937() {
    super(false, false, true, true, false, false, true);
  }
}
