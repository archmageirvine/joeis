package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221888 Number of nX4 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221888 extends ArraySelector {

  /** Construct the sequence. */
  public A221888() {
    super(1, new TurnRestrictedOccupancies(false, true, true, false, true, false, false), 1, 1, n -> new int[] {n, 4}, true);
  }
}
