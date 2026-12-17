package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221784 Number of n X 5 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221784 extends ArraySelector {

  /** Construct the sequence. */
  public A221784() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, false), 1, 1, n -> new int[] {n, 5}, true);
  }
}
