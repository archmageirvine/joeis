package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221750 Number of n X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221750 extends ArraySelector {

  /** Construct the sequence. */
  public A221750() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, false, false, true), 1, 1, n -> new int[] {n, n}, true);
  }
}
