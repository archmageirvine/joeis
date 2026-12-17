package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221798 Number of nX5 arrays of occupancy after each element moves to some horizontal or vertical neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221798 extends ArraySelector {

  /** Construct the sequence. */
  public A221798() {
    super(1, new TurnRestrictedOccupancies(true, false, false, false, false, false, true), 1, 1, n -> new int[] {n, 5}, true);
  }
}
