package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221607 Number of nX6 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221607 extends ArraySelector {

  /** Construct the sequence. */
  public A221607() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, true), 1, 1, n -> new int[] {n, 6}, true);
  }
}
