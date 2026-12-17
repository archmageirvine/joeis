package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;

/**
 * A221755 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221755 extends TurnRestrictedOccupancies {

  /** Construct the sequence. */
  public A221755() {
    super(false, false, true, false, false, false, true);
  }
}
