package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221936 Number of nX6 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221936 extends ArraySelector {

  /** Construct the sequence. */
  public A221936() {
    super(1, new TurnRestrictedOccupancies(false, false, true, true, false, false, true), 1, 1, n -> new int[] {n, 6}, true);
  }
}
