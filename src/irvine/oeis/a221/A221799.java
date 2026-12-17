package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221799 Number of nX6 arrays of occupancy after each element moves to some horizontal or vertical neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221799 extends ArraySelector {

  /** Construct the sequence. */
  public A221799() {
    super(1, new TurnRestrictedOccupancies(true, false, false, false, false, false, true), 1, 1, n -> new int[] {n, 6}, true);
  }
}
