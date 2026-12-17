package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221771 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221771 extends ArraySelector {

  /** Construct the sequence. */
  public A221771() {
    super(1, new TurnRestrictedOccupancies(true, false, false, true, true, false, true), 1, 1, n -> new int[] {n, 4}, true);
  }
}
