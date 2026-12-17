package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221758 Number of 4Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221758 extends ArraySelector {

  /** Construct the sequence. */
  public A221758() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, false, false, true), 1, 1, n -> new int[] {4, n}, true);
  }
}
