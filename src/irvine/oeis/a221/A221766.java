package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221766 Number of nX5 arrays of occupancy after each element moves to some horizontal or vertical neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221766 extends ArraySelector {

  /** Construct the sequence. */
  public A221766() {
    super(1, new TurnRestrictedOccupancies(true, false, false, false, true, false, false), 1, 1, n -> new int[] {n, 5}, true);
  }
}
