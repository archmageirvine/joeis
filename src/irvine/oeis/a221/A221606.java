package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221606 Number of nX5 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221606 extends ArraySelector {

  /** Construct the sequence. */
  public A221606() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, true), 1, 1, n -> new int[] {n, 5}, true);
  }
}
