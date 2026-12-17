package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221426 Number of n X 3 arrays of occupancy after each element moves to some horizontal or vertical neighbor, without consecutive moves in the same direction.
 * @author Gregory Morse
 */
public class A221426 extends ArraySelector {

  /** Construct the sequence. */
  public A221426() {
    super(1, new TurnRestrictedOccupancies(true, false, false, false, false, true, true), 1, 1, n -> new int[] {n, 3}, true);
  }
}
