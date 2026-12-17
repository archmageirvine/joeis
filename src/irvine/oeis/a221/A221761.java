package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221761 Number of 7Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221761 extends ArraySelector {

  /** Construct the sequence. */
  public A221761() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, false, false, true), 1, 1, n -> new int[] {7, n}, true);
  }
}
