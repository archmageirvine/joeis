package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221479 Number of nX4 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without consecutive moves in the same direction.
 * @author Gregory Morse
 */
public class A221479 extends ArraySelector {

  /** Construct the sequence. */
  public A221479() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, false, true, true), 1, 1, n -> new int[] {n, 4}, true);
  }
}
