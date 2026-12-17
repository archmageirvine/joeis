package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221789 Number of 4Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, without 2-loops or left turns.
 * @author Gregory Morse
 */
public class A221789 extends ArraySelector {

  /** Construct the sequence. */
  public A221789() {
    super(1, new TurnRestrictedOccupancies(false, false, true, false, true, false, false), 1, 1, n -> new int[] {4, n}, true);
  }
}
