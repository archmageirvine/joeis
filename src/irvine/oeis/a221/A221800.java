package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;

/**
 * A221800 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or vertical neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221800 extends TurnRestrictedOccupancies {

  /** Construct the sequence. */
  public A221800() {
    super(true, false, false, false, false, false, true);
  }
}
