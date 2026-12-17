package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221754 Number of nX7 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221754 extends ArraySelector {

  /** Construct the sequence. */
  public A221754() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, false, false, true), 1, 1, n -> new int[] {n, 7}, true);
  }
}
