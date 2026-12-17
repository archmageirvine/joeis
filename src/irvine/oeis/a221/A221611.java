package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221611 Number of 3 X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221611 extends ArraySelector {

  /** Construct the sequence. */
  public A221611() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, true), 1, 1, n -> new int[] {3, n}, true);
  }
}
