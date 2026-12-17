package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221735 Number of nX6 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221735 extends ArraySelector {

  /** Construct the sequence. */
  public A221735() {
    super(1, new TurnRestrictedOccupancies(false, false, true, true, true, false, true), 1, 1, n -> new int[] {n, 6}, true);
  }
}
