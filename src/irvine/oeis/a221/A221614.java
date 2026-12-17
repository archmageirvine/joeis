package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221614 Number of 6Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221614 extends ArraySelector {

  /** Construct the sequence. */
  public A221614() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, true), 1, 1, n -> new int[] {6, n}, true);
  }
}
