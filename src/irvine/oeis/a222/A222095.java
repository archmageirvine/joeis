package irvine.oeis.a222;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222095 Number of 3Xn arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A222095 extends ArraySelector {

  /** Construct the sequence. */
  public A222095() {
    super(1, new TurnRestrictedOccupancies(true, false, true, true, true, false, true), 1, 1, n -> new int[] {3, n}, true);
  }
}
