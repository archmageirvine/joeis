package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221765 Number of nX4 arrays of occupancy after each element moves to some horizontal or vertical neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221765 extends ArraySelector {

  /** Construct the sequence. */
  public A221765() {
    super(1, new TurnRestrictedOccupancies(true, false, false, false, true, false, false), 1, 1, n -> new int[] {n, 4}, true);
  }
}
