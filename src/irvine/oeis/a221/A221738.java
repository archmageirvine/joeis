package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221738 Number of 3Xn arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221738 extends ArraySelector {

  /** Construct the sequence. */
  public A221738() {
    super(1, new TurnRestrictedOccupancies(false, false, true, true, true, false, true), 1, 1, n -> new int[] {3, n}, true);
  }
}
