package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221786 Number of nX7 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221786 extends ArraySelector {

  /** Construct the sequence. */
  public A221786() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, false), 1, 1, n -> new int[] {n, 7}, true);
  }
}
