package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221790 Number of 5 X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221790 extends ArraySelector {

  /** Construct the sequence. */
  public A221790() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, false), 1, 1, n -> new int[] {5, n}, true);
  }
}
