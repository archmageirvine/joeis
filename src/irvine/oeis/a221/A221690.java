package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221690 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, without consecutive moves in the same direction.
 * @author Gregory Morse
 */
public class A221690 extends ArraySelector {

  /** Construct the sequence. */
  public A221690() {
    super(1, new TurnRestrictedOccupancies(false, false, true, true, false, true, true), 1, 1, n -> new int[] {n, 4}, true);
  }
}
