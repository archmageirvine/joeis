package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221489 Number of 7Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without consecutive moves in the same direction.
 * @author Gregory Morse
 */
public class A221489 extends ArraySelector {

  /** Construct the sequence. */
  public A221489() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, false, true, true), 1, 1, n -> new int[] {7, n}, true);
  }
}
