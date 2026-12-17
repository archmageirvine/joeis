package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221653 Number of n X 3 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221653 extends ArraySelector {

  /** Construct the sequence. */
  public A221653() {
    super(1, new TurnRestrictedOccupancies(false, true, true, false, true, false, true), 1, 1, n -> new int[] {n, 3}, true);
  }
}
