package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;

/**
 * A221787 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221787 extends TurnRestrictedOccupancies {

  /** Construct the sequence. */
  public A221787() {
    super(false, false, true, false, true, false, false);
  }
}
